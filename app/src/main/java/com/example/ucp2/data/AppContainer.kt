package com.example.ucp2.data

import android.content.Context
import com.example.ucp2.data.local.SessionManager
import com.example.ucp2.data.repository.TernakRepository
import okhttp3.logging.HttpLoggingInterceptor

interface AppContainer {
    val sessionManager: SessionManager
    val ternakRepository: TernakRepository
}

class DefaultAppContainer(context: Context) : AppContainer {

    // 10.0.2.2 mengarah ke localhost komputer dari Android Emulator
    private val baseUrl = "http://10.0.2.2:3000/api/v1/"

    override val sessionManager: SessionManager by lazy {
        SessionManager(context)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
}