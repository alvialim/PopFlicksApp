package com.popflicks.domain.usecase

import com.popflicks.domain.model.Cast
import com.popflicks.domain.repository.MovieRepository
import javax.inject.Inject

class GetMovieCastUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int): Result<List<Cast>> {
        return repository.getMovieCast(movieId)
    }
}
