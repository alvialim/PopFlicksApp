package com.popflicks.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.popflicks.domain.model.Cast
import com.popflicks.domain.model.Movie
import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.usecase.AddToWatchlistUseCase
import com.popflicks.domain.usecase.GetMovieCastUseCase
import com.popflicks.domain.usecase.GetMovieDetailUseCase
import com.popflicks.domain.usecase.GetSimilarMoviesUseCase
import com.popflicks.domain.usecase.IsInWatchlistUseCase
import com.popflicks.domain.usecase.RemoveFromWatchlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    private val getMovieCastUseCase: GetMovieCastUseCase,
    private val getSimilarMoviesUseCase: GetSimilarMoviesUseCase,
    private val addToWatchlistUseCase: AddToWatchlistUseCase,
    private val removeFromWatchlistUseCase: RemoveFromWatchlistUseCase,
    private val isInWatchlistUseCase: IsInWatchlistUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val movieId: Int = checkNotNull(savedStateHandle["movieId"])

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    val similarMovies: Flow<PagingData<Movie>> = getSimilarMoviesUseCase(movieId)
        .cachedIn(viewModelScope)

    val isInWatchlist: StateFlow<Boolean> = isInWatchlistUseCase(movieId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    init {
        loadMovieDetails()
    }

    private fun loadMovieDetails() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            
            val detailDeferred = async { getMovieDetailUseCase(movieId) }
            val castDeferred = async { getMovieCastUseCase(movieId) }

            val detailResult = detailDeferred.await()
            val castResult = castDeferred.await()

            if (detailResult.isSuccess && castResult.isSuccess) {
                _uiState.value = DetailUiState.Success(
                    movie = detailResult.getOrThrow(),
                    cast = castResult.getOrThrow()
                )
            } else {
                val errorMsg = detailResult.exceptionOrNull()?.message 
                    ?: castResult.exceptionOrNull()?.message 
                    ?: "Unknown error"
                _uiState.value = DetailUiState.Error(
                    message = errorMsg,
                    isOffline = errorMsg.contains("internet", ignoreCase = true)
                )
            }
        }
    }

    fun retry() {
        loadMovieDetails()
    }

    fun toggleWatchlist() {
        val currentState = _uiState.value
        if (currentState is DetailUiState.Success) {
            viewModelScope.launch {
                if (isInWatchlist.value) {
                    removeFromWatchlistUseCase(movieId)
                } else {
                    addToWatchlistUseCase(currentState.movie)
                }
            }
        }
    }
}

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val movie: MovieDetail, val cast: List<Cast>) : DetailUiState()
    data class Error(val message: String, val isOffline: Boolean = false) : DetailUiState()
}
