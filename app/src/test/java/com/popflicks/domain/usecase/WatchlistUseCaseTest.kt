package com.popflicks.domain.usecase

import com.popflicks.domain.model.MovieDetail
import com.popflicks.domain.repository.WatchlistRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WatchlistUseCaseTest {

    private val watchlistRepository: WatchlistRepository = mockk()
    private lateinit var addToWatchlistUseCase: AddToWatchlistUseCase
    private lateinit var removeFromWatchlistUseCase: RemoveFromWatchlistUseCase

    private val fakeMovie = MovieDetail(
        id = 123,
        title = "Inception",
        overview = "A thief who steals corporate secrets...",
        posterPath = "/poster.jpg",
        backdropPath = "/backdrop.jpg",
        voteAverage = 8.8,
        releaseDate = "2010",
        genres = listOf("Action", "Sci-Fi"),
        runtime = 148
    )

    @Before
    fun setup() {
        addToWatchlistUseCase = AddToWatchlistUseCase(watchlistRepository)
        removeFromWatchlistUseCase = RemoveFromWatchlistUseCase(watchlistRepository)
    }

    @Test
    fun `addToWatchlistUseCase calls repository addToWatchlist with correct movie`() = runTest {
        // Arrange
        coEvery { watchlistRepository.addToWatchlist(any()) } returns Unit

        // Act
        addToWatchlistUseCase(fakeMovie)

        // Assert
        coVerify(exactly = 1) { watchlistRepository.addToWatchlist(fakeMovie) }
    }

    @Test
    fun `removeFromWatchlistUseCase calls repository removeFromWatchlist with correct movieId`() = runTest {
        // Arrange
        val movieId = 123
        coEvery { watchlistRepository.removeFromWatchlist(any()) } returns Unit

        // Act
        removeFromWatchlistUseCase(movieId)

        // Assert
        coVerify(exactly = 1) { watchlistRepository.removeFromWatchlist(movieId) }
    }

    @Test
    fun `removeFromWatchlistUseCase does not call addToWatchlist when removing`() = runTest {
        // Arrange
        val movieId = 123
        coEvery { watchlistRepository.removeFromWatchlist(any()) } returns Unit

        // Act
        removeFromWatchlistUseCase(movieId)

        // Assert
        coVerify(exactly = 0) { watchlistRepository.addToWatchlist(any()) }
    }
}
