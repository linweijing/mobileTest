package com.example.booking

import android.app.Application
import android.content.Context

/**
 * application实现
 */
class BookingApplication : Application() {

    companion object {
        /**
         * 应用上下文
         */
        lateinit var appContext: Context
            private set
    }

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
    }
}
