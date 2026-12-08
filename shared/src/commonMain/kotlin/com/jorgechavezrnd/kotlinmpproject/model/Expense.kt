package com.jorgechavezrnd.kotlinmpproject.model

data class Expense(
    val id: Long = -1,
    val amount: Double,
    val category: ExpenseCategory,
    val description: String
)

enum class ExpenseCategory {
    GROCERIES,
    PARTY,
    SNACKS,
    COFFEE,
    CAR,
    HOUSE,
    OTHER
}
