package com.popflicks.domain.usecase

import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.repository.WatchlistRepository
import javax.inject.Inject

class AddToWatchlistUseCase @Inject constructor(
    private val repository: WatchlistRepository
) {
    suspend operator fun invoke(movie: MovieDetail) {
        repository.addToWatchlist(movie)
    }
}
