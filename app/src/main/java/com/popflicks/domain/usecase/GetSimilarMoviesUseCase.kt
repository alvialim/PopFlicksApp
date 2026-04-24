package com.popflicks.domain.usecase

import androidx.paging.PagingData
import com.popflicks.domain.model.Movie
import com.popflicks.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSimilarMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(movieId: Int): Flow<PagingData<Movie>> {
        return repository.getSimilarMovies(movieId)
    }
}
