package com.popflicks.data.repository

import android.content.Context
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.popflicks.data.local.CachedMovieDao
import com.popflicks.data.mapper.toCacheEntity
import com.popflicks.data.mapper.toDomain
import com.popflicks.data.remote.MovieListResponseDto
import com.popflicks.data.remote.toNetworkError
import com.popflicks.domain.model.Movie
import java.io.IOException
import java.net.ConnectException
import java.net.UnknownHostException

class MoviePagingSource(
    private val context: Context,
    private val cachedMovieDao: CachedMovieDao,
    private val fetchMovies: suspend (Int) -> MovieListResponseDto,
    private val onOfflineStatusChanged: (Boolean) -> Unit = {}
) : PagingSource<Int, Movie>() {

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1
        return try {
            val response = fetchMovies(page)
            val uniqueMovies = response.results.map { it.toDomain() }.distinctBy { it.id }
            
            // Save to cache
            if (page == 1) cachedMovieDao.clearAll()
            cachedMovieDao.insertAll(uniqueMovies.map { it.toCacheEntity(page) })
            
            onOfflineStatusChanged(false)
            
            LoadResult.Page(
                data = uniqueMovies,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (uniqueMovies.isEmpty()) null else page + 1
            )
        } catch (e: Throwable) {
            val networkError = e.toNetworkError()
            val userMessage = networkError.toUserMessage(context)
            
            if (e is UnknownHostException || e is ConnectException || e is IOException) {
                val cachedMovies = cachedMovieDao.getMoviesByPage(page)
                if (cachedMovies.isNotEmpty()) {
                    onOfflineStatusChanged(true)
                    return LoadResult.Page(
                        data = cachedMovies.map { it.toDomain() },
                        prevKey = if (page == 1) null else page - 1,
                        nextKey = if (cachedMovies.isEmpty()) null else page + 1
                    )
                }
            }
            LoadResult.Error(Exception(userMessage))
        }
    }
}
