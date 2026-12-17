package com.example.demoproject

import android.app.Application

class CpStatsApp : Application() {
    val container by lazy { AppContainer(this) }
}
