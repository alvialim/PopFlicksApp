package com.popflicks.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        MovieEntity::class,
        WatchlistEntity::class,
        CachedMovieEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class PopFlicksDatabase : RoomDatabase() {
    abstract val movieDao: MovieDao
    abstract val watchlistDao: WatchlistDao
    abstract val cachedMovieDao: CachedMovieDao
}
