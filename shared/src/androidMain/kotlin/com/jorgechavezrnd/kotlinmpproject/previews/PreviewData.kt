package com.jorgechavezrnd.kotlinmpproject.previews

import com.jorgechavezrnd.kotlinmpproject.model.Expense
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory

internal val previewExpenses = listOf(
    Expense(id = 1, amount = 70.0, category = ExpenseCategory.GROCERIES, description = "Weekly buy"),
    Expense(id = 2, amount = 10.2, category = ExpenseCategory.SNACKS, description = "Homies"),
    Expense(id = 3, amount = 21000.0, category = ExpenseCategory.CAR, description = "Audi A1"),
    Expense(id = 4, amount = 15.0, category = ExpenseCategory.COFFEE, description = "Beans and cream"),
    Expense(id = 5, amount = 25.0, category = ExpenseCategory.PARTY, description = "Weekend party"),
    Expense(id = 6, amount = 120.0, category = ExpenseCategory.HOUSE, description = "Expenses"),
    Expense(id = 7, amount = 25.0, category = ExpenseCategory.OTHER, description = "CLEANING")
)
