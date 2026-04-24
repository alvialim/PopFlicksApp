package com.popflicks.data.remote

import com.popflicks.domain.model.NetworkError
import retrofit2.HttpException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun Throwable.toNetworkError(): NetworkError = when (this) {
    is UnknownHostException -> NetworkError.NoInternet
    is ConnectException -> NetworkError.NoInternet
    is SocketTimeoutException -> NetworkError.Timeout
    is HttpException -> NetworkError.ServerError(code())
    else -> NetworkError.Unknown(message)
}
