package com.popflicks.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CachedMovieDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(movies: List<CachedMovieEntity>)

    @Query("SELECT * FROM cached_movies WHERE page = :page")
    suspend fun getMoviesByPage(page: Int): List<CachedMovieEntity>

    @Query("DELETE FROM cached_movies")
    suspend fun clearAll()
}
