package com.popflicks.domain.usecase

import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.repository.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWatchlistUseCase @Inject constructor(
    private val repository: WatchlistRepository
) {
    operator fun invoke(): Flow<List<MovieDetail>> {
        return repository.getWatchlist()
    }
}
