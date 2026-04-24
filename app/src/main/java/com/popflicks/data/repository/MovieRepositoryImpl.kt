package com.popflicks.data.repository

import android.content.Context
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.popflicks.data.local.PopFlicksDatabase
import com.popflicks.data.mapper.toDomain
import com.popflicks.data.remote.TmdbApiService
import com.popflicks.data.remote.toNetworkError
import com.popflicks.domain.model.Cast
import com.popflicks.domain.model.Movie
import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.repository.MovieRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: TmdbApiService,
    private val db: PopFlicksDatabase,
    @ApplicationContext private val context: Context
) : MovieRepository {

    override fun getPopularMovies(onOfflineStatusChanged: (Boolean) -> Unit): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { 
                MoviePagingSource(
                    context = context,
                    cachedMovieDao = db.cachedMovieDao,
                    fetchMovies = { api.getPopularMovies(it) },
                    onOfflineStatusChanged = onOfflineStatusChanged
                ) 
            }
        ).flow
    }

    override suspend fun getMovieDetail(movieId: Int): Result<MovieDetail> {
        return try {
            val response = api.getMovieDetails(movieId)
            Result.success(response.toDomain())
        } catch (e: Throwable) {
            Result.failure(Exception(e.toNetworkError().toUserMessage(context)))
        }
    }

    override suspend fun getMovieCast(movieId: Int): Result<List<Cast>> {
        return try {
            val response = api.getMovieCredits(movieId)
            Result.success(response.cast.map { it.toDomain() })
        } catch (e: Throwable) {
            Result.failure(Exception(e.toNetworkError().toUserMessage(context)))
        }
    }

    override fun getSimilarMovies(movieId: Int): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { 
                MoviePagingSource(
                    context = context,
                    cachedMovieDao = db.cachedMovieDao,
                    fetchMovies = { api.getSimilarMovies(movieId, it) }
                ) 
            }
        ).flow
    }

    override fun searchMovies(query: String): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { 
                MoviePagingSource(
                    context = context,
                    cachedMovieDao = db.cachedMovieDao,
                    fetchMovies = { api.searchMovies(query, it) }
                ) 
            }
        ).flow
    }
}
