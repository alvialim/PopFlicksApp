package com.popflicks.domain.usecase

import com.popflicks.domain.repository.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IsInWatchlistUseCase @Inject constructor(
    private val repository: WatchlistRepository
) {
    operator fun invoke(movieId: Int): Flow<Boolean> {
        return repository.isInWatchlist(movieId)
    }
}
