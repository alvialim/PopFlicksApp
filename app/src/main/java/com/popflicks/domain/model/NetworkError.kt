package com.popflicks.domain.model

import android.content.Context
import com.popflicks.R

sealed class NetworkError {
    object NoInternet : NetworkError()
    object Timeout : NetworkError()
    data class ServerError(val code: Int) : NetworkError()
    data class Unknown(val cause: String?) : NetworkError()

    fun toUserMessage(context: Context): String = when (this) {
        is NoInternet -> context.getString(R.string.error_no_internet)
        is Timeout -> context.getString(R.string.error_timeout)
        is ServerError -> when (code) {
            401 -> context.getString(R.string.error_auth)
            404 -> context.getString(R.string.error_not_found)
            429 -> context.getString(R.string.error_too_many_requests)
            in 500..599 -> context.getString(R.string.error_server, code)
            else -> context.getString(R.string.error_unexpected, code)
        }
        is Unknown -> context.getString(R.string.error_unknown, cause ?: context.getString(R.string.unknown_error))
    }
}
