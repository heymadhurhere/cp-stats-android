package com.example.demoproject

import com.example.demoproject.domain.AppError
import com.example.demoproject.domain.UserNotFoundException
import com.example.demoproject.domain.toAppError
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException

class AppErrorTest {

    private fun httpError(code: Int) =
        HttpException(Response.error<Any>(code, "".toResponseBody()))

    @Test
    fun timeout_becomesTimeout() {
        assertEquals(AppError.Timeout, SocketTimeoutException().toAppError())
    }

    @Test
    fun code400_becomesUserNotFound() {
        assertEquals(AppError.UserNotFound, httpError(400).toAppError())
    }

    @Test
    fun ioException_becomesNoInternet() {
        assertEquals(AppError.NoInternet, IOException().toAppError())
    }

    @Test
    fun code500_becomesServer() {
        assertEquals(AppError.Server(500), httpError(500).toAppError())
    }

    @Test
    fun userNotFoundException_becomesUserNotFound() {
        assertEquals(AppError.UserNotFound, UserNotFoundException().toAppError())
    }
}
