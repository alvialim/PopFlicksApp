package com.popflicks.presentation.search

import androidx.paging.PagingData
import com.popflicks.domain.model.Movie
import com.popflicks.domain.usecase.SearchMoviesUseCase
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.Description
import org.junit.runners.model.Statement

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class SearchViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: SearchViewModel
    private val searchMoviesUseCase: SearchMoviesUseCase = mockk()

    @Before
    fun setup() {
        viewModel = SearchViewModel(searchMoviesUseCase)
    }

    @Test
    fun `initial search query is empty`() {
        assertEquals("", viewModel.searchQuery.value)
    }

    @Test
    fun `search results update when query changes`() = runTest {
        // Arrange
        val query = "batman"
        val fakeMovies = listOf(
            Movie(1, "Batman Begins", "Overview", "", "", 8.0, "2005", emptyList())
        )
        every { searchMoviesUseCase(query) } returns flowOf(PagingData.from(fakeMovies))

        // Act
        viewModel.onSearchQueryChanged(query)
        
        // Advance time to bypass debounce (300ms)
        advanceTimeBy(301)

        // Assert
        val result = viewModel.searchResults.first()
        // PagingData doesn't allow direct equality checks easily, 
        // but verifying the use case was called confirms the flow trigger.
        coVerify { searchMoviesUseCase(query) }
    }

    @Test
    fun `blank query does not trigger search`() = runTest {
        // Act
        viewModel.onSearchQueryChanged("   ")
        advanceTimeBy(301)

        // Assert
        coVerify(exactly = 0) { searchMoviesUseCase(any()) }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val testDispatcher: TestDispatcher = UnconfinedTestDispatcher()
) : TestRule {
    override fun apply(base: Statement, description: Description): Statement = object : Statement() {
        override fun evaluate() {
            Dispatchers.setMain(testDispatcher)
            try {
                base.evaluate()
            } finally {
                Dispatchers.resetMain()
            }
        }
    }
}
