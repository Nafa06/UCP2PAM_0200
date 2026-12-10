package com.example.ucp2

import android.app.Application
import com.example.ucp2.data.AppContainer
import com.example.ucp2.data.DefaultAppContainer

class TernakKuApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}