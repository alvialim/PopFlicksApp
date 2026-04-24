package com.popflicks.util

object ImageUtils {
    private const val BASE_IMAGE_URL = "https://image.tmdb.org/t/p/"
    
    fun getPosterUrl(path: String?, size: String = "w500"): String {
        if (path.isNullOrBlank()) return ""
        return "$BASE_IMAGE_URL$size$path"
    }

    fun getBackdropUrl(path: String?, size: String = "w780"): String {
        if (path.isNullOrBlank()) return ""
        return "$BASE_IMAGE_URL$size$path"
    }
}
