package com.jorgechavezrnd.kotlinmpproject

import android.app.Application
import com.jorgechavezrnd.kotlinmpproject.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class ExpensesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@ExpensesApp)
        }
    }
}
