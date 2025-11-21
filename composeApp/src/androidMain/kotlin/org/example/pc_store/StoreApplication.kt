package org.example.pc_store

import android.app.Application
import org.koin.core.context.startKoin

class StoreApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            modules(appModule)
        }
    }
}