package com.example.ucp2.data

import com.example.ucp2.data.local.SessionManager
import com.example.ucp2.data.repository.TernakRepository

interface AppContainer {
    val sessionManager: SessionManager
    val ternakRepository: TernakRepository
}
}