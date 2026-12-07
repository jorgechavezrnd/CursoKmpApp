package com.jorgechavezrnd.kotlinmpproject.data

import com.jorgechavezrnd.kotlinmpproject.domain.ExpenseRepository
import com.jorgechavezrnd.kotlinmpproject.model.Expense
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory

class ExpenseRepoImpl(private val expenseManager: ExpenseManager) : ExpenseRepository {
    override fun getAllExpenses(): List<Expense> {
        return expenseManager.fakeExpenseList
    }

    override fun addExpense(expense: Expense) {
        expenseManager.addNewExpense(expense)
    }

    override fun editExpense(expense: Expense) {
        expenseManager.editExpense(expense)
    }

    override fun getCategories(): List<ExpenseCategory> {
        return expenseManager.getCategories()
    }

    override fun deleteExpense(expense: Expense): List<Expense> {
        return expenseManager.deleteExpense(expense)
    }
}
