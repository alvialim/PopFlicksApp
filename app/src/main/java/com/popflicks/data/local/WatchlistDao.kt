package com.popflicks.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchlistDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: WatchlistEntity)

    @Delete
    suspend fun delete(movie: WatchlistEntity)

    @Query("SELECT * FROM watchlist")
    fun getAllMovies(): Flow<List<WatchlistEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM watchlist WHERE id = :movieId)")
    fun isMovieInWatchlist(movieId: Int): Flow<Boolean>
    @Query("DELETE FROM watchlist WHERE id = :movieId")
    suspend fun deleteById(movieId: Int)
}
