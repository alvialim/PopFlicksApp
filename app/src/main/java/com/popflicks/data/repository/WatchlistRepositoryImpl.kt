package com.popflicks.data.repository

import com.popflicks.data.local.WatchlistDao
import com.popflicks.data.mapper.toDomain
import com.popflicks.data.mapper.toEntity
import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.repository.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WatchlistRepositoryImpl @Inject constructor(
    private val dao: WatchlistDao
) : WatchlistRepository {

    override suspend fun addToWatchlist(movie: MovieDetail) {
        dao.insert(movie.toEntity())
    }

    override suspend fun removeFromWatchlist(movieId: Int) {
        dao.deleteById(movieId)
    }

    override fun getWatchlist(): Flow<List<MovieDetail>> {
        return dao.getAllMovies().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun isInWatchlist(movieId: Int): Flow<Boolean> {
        return dao.isMovieInWatchlist(movieId)
    }
}
