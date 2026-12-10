package com.example.ucp2.data

import android.content.Context
import com.example.ucp2.data.local.SessionManager
import com.example.ucp2.data.remote.AuthInterceptor
import com.example.ucp2.data.remote.TernakApiService
import com.example.ucp2.data.repository.NetworkTernakRepository
import com.example.ucp2.data.repository.TernakRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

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

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(sessionManager))
            .addInterceptor(loggingInterceptor)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val retrofitService: TernakApiService by lazy {
        retrofit.create(TernakApiService::class.java)
    }

    override val ternakRepository: TernakRepository by lazy {
        NetworkTernakRepository(retrofitService, sessionManager)
    }
}