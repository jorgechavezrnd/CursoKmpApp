package com.jorgechavezrnd.kotlinmpproject.data

import app.cash.sqldelight.db.SqlDriver
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseDatabase

expect class DriverFactory {
    fun createDriver(): SqlDriver
}

fun createDatabase(driverFactory: DriverFactory): ExpenseDatabase {
    val driver = driverFactory.createDriver()
    return ExpenseDatabase(driver)
}
