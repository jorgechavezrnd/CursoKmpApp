package com.jorgechavezrnd.kotlinmpproject.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseDatabase

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(ExpenseDatabase.Schema, context, "expenses.db")
    }
}
