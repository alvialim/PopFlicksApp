package com.popflicks.domain.repository

import androidx.paging.PagingData
import com.popflicks.domain.model.Cast
import com.popflicks.domain.model.Movie
import com.popflicks.domain.model.MovieDetail
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun getPopularMovies(onOfflineStatusChanged: (Boolean) -> Unit = {}): Flow<PagingData<Movie>>
    suspend fun getMovieDetail(movieId: Int): Result<MovieDetail>
    suspend fun getMovieCast(movieId: Int): Result<List<Cast>>
    fun getSimilarMovies(movieId: Int): Flow<PagingData<Movie>>
    fun searchMovies(query: String): Flow<PagingData<Movie>>
}
