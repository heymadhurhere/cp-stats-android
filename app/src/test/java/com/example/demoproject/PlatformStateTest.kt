package com.example.demoproject

import com.example.demoproject.data.local.entity.StatsEntity
import com.example.demoproject.domain.AppError
import com.example.demoproject.domain.Platform
import com.example.demoproject.ui.stats.PlatformState
import com.example.demoproject.ui.stats.toPlatformState
import org.junit.Assert.assertEquals
import org.junit.Test

class PlatformStateTest {

    private val saved = StatsEntity(
        platform = Platform.CODEFORCES,
        handle = "tourist",
        solved = 100,
        updatedAtMillis = 5_000L
    )

    @Test
    fun savedNumber_noError_isReady() =
        assertEquals(PlatformState.Ready(100, 5_000L, null), toPlatformState(saved, null))

    @Test
    fun savedNumber_withError_keepsNumber() =
        assertEquals(
            PlatformState.Ready(100, 5_000L, AppError.NoInternet),
            toPlatformState(saved, AppError.NoInternet)
        )

    // TODO 2: nothing saved, with an error → PlatformState.Error(AppError.NoInternet)
    @Test
    fun nothingSaved_withError_isError() =
        assertEquals(
            PlatformState.Error(AppError.NoInternet),
            toPlatformState(null, AppError.NoInternet)
        )

    // TODO 3: nothing saved, no error → PlatformState.Loading
    @Test
    fun nothingSaved_noError_isLoading() =
        assertEquals(PlatformState.Loading, toPlatformState(null, null))
}