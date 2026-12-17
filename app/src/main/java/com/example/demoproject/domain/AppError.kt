package com.example.demoproject.domain

import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

sealed interface AppError {
    data object NoInternet : AppError
    data object Timeout : AppError
    data object UserNotFound : AppError
    data class Server(val code: Int) : AppError
    data object Unexpected : AppError
}

class UserNotFoundException : Exception()

fun Throwable.toAppError(): AppError = when (this) {
    is SocketTimeoutException -> AppError.Timeout
    is IOException -> AppError.NoInternet
    is HttpException -> if (code() == 400) AppError.UserNotFound else AppError.Server(code())
    is UserNotFoundException -> AppError.UserNotFound
    else -> AppError.Unexpected
}