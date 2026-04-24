package com.popflicks.presentation.watchlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.usecase.GetWatchlistUseCase
import com.popflicks.domain.usecase.RemoveFromWatchlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WatchlistViewModel @Inject constructor(
    private val getWatchlistUseCase: GetWatchlistUseCase,
    private val removeFromWatchlistUseCase: RemoveFromWatchlistUseCase
) : ViewModel() {

    val uiState: StateFlow<WatchlistUiState> = getWatchlistUseCase()
        .map { movies ->
            if (movies.isEmpty()) {
                WatchlistUiState.Empty
            } else {
                WatchlistUiState.Success(movies)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = WatchlistUiState.Loading
        )

    fun removeFromWatchlist(movieId: Int) {
        viewModelScope.launch {
            removeFromWatchlistUseCase(movieId)
        }
    }
}

sealed class WatchlistUiState {
    object Loading : WatchlistUiState()
    object Empty : WatchlistUiState()
    data class Success(val movies: List<MovieDetail>) : WatchlistUiState()
}
