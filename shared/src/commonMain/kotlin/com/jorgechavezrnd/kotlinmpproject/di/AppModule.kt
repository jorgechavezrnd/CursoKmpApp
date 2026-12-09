package com.jorgechavezrnd.kotlinmpproject.di

import com.jorgechavezrnd.kotlinmpproject.data.DriverFactory
import com.jorgechavezrnd.kotlinmpproject.data.ExpenseManager
import com.jorgechavezrnd.kotlinmpproject.data.ExpenseRepoImpl
import com.jorgechavezrnd.kotlinmpproject.data.createDatabase
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseDatabase
import com.jorgechavezrnd.kotlinmpproject.domain.ExpenseRepository
import com.jorgechavezrnd.kotlinmpproject.presentation.ExpensesViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    single { ExpenseManager }
    single<ExpenseDatabase> { createDatabase(get<DriverFactory>()) }
    singleOf(::ExpenseRepoImpl) bind ExpenseRepository::class
    viewModelOf(::ExpensesViewModel)
}
