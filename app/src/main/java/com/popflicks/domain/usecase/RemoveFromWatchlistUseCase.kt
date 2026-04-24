package com.popflicks.domain.usecase

import com.popflicks.domain.repository.WatchlistRepository
import javax.inject.Inject

class RemoveFromWatchlistUseCase @Inject constructor(
    private val repository: WatchlistRepository
) {
    suspend operator fun invoke(movieId: Int) {
        repository.removeFromWatchlist(movieId)
    }
}
