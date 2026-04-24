package com.popflicks.domain.repository

import com.popflicks.domain.model.MovieDetail
import kotlinx.coroutines.flow.Flow

interface WatchlistRepository {
    suspend fun addToWatchlist(movie: MovieDetail)
    suspend fun removeFromWatchlist(movieId: Int)
    fun getWatchlist(): Flow<List<MovieDetail>>
    fun isInWatchlist(movieId: Int): Flow<Boolean>
}
