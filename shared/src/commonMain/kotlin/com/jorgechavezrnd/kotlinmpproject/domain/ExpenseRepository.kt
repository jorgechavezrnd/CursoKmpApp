package com.jorgechavezrnd.kotlinmpproject.domain

import com.jorgechavezrnd.kotlinmpproject.model.Expense
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory

interface ExpenseRepository {
    fun getAllExpenses(): List<Expense>
    fun addExpense(expense: Expense)
    fun editExpense(expense: Expense)
    fun getCategories(): List<ExpenseCategory>
    fun deleteExpense(expense: Expense): List<Expense>
}
