package com.jorgechavezrnd.kotlinmpproject.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseDatabase

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(ExpenseDatabase.Schema, "expenses.db")
    }
}
