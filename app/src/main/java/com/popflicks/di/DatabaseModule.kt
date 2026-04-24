package com.popflicks.di

import android.content.Context
import androidx.room.Room
import com.popflicks.data.local.MovieDao
import com.popflicks.data.local.PopFlicksDatabase
import com.popflicks.data.local.WatchlistDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun providePopFlicksDatabase(
        @ApplicationContext context: Context
    ): PopFlicksDatabase {
        return Room.databaseBuilder(
            context,
            PopFlicksDatabase::class.java,
            "popflicks_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideMovieDao(db: PopFlicksDatabase): MovieDao {
        return db.movieDao
    }

    @Provides
    @Singleton
    fun provideWatchlistDao(db: PopFlicksDatabase): WatchlistDao {
        return db.watchlistDao
    }
}
