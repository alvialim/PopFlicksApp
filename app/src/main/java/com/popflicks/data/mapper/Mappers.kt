package com.popflicks.data.mapper

import com.popflicks.data.local.CachedMovieEntity
import com.popflicks.data.local.WatchlistEntity
import com.popflicks.data.remote.CastDto
import com.popflicks.data.remote.MovieDetailDto
import com.popflicks.data.remote.MovieDto
import com.popflicks.domain.model.Cast
import com.popflicks.domain.model.Movie
import com.popflicks.domain.model.MovieDetail
import com.popflicks.util.ImageUtils

fun MovieDto.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterPath = ImageUtils.getPosterUrl(posterPath),
        backdropPath = ImageUtils.getBackdropUrl(backdropPath),
        voteAverage = voteAverage,
        releaseDate = releaseDate ?: "",
        genreIds = genreIds ?: emptyList()
    )
}

fun MovieDetailDto.toDomain(): MovieDetail {
    return MovieDetail(
        id = id,
        title = title,
        overview = overview,
        posterPath = ImageUtils.getPosterUrl(posterPath),
        backdropPath = ImageUtils.getBackdropUrl(backdropPath),
        voteAverage = voteAverage,
        releaseDate = releaseDate ?: "",
        runtime = runtime,
        genres = genres?.map { it.name } ?: emptyList()
    )
}

fun CastDto.toDomain(): Cast {
    return Cast(
        id = id,
        name = name,
        character = character,
        profilePath = ImageUtils.getPosterUrl(profilePath)
    )
}

fun WatchlistEntity.toDomain(): MovieDetail {
    return MovieDetail(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        runtime = runtime,
        genres = if (genres.isBlank()) emptyList() else genres.split(",")
    )
}

fun Movie.toCacheEntity(page: Int): CachedMovieEntity {
    return CachedMovieEntity(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        page = page
    )
}

fun CachedMovieEntity.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        genreIds = emptyList() // Room doesn't store list of ints easily here, ok for cache
    )
}

fun MovieDetail.toEntity(): WatchlistEntity {
    return WatchlistEntity(
        id = id,
        title = title,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        runtime = runtime,
        genres = genres.joinToString(",")
    )
}
