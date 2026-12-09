package com.jorgechavezrnd.kotlinmpproject.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseDatabase
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseEntity
import com.jorgechavezrnd.kotlinmpproject.domain.ExpenseRepository
import com.jorgechavezrnd.kotlinmpproject.model.Expense
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class ExpenseRepoImpl(database: ExpenseDatabase) : ExpenseRepository {

    private val queries = database.expenseQueries

    override fun getAllExpenses(): Flow<List<Expense>> =
        queries.selectAll()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { entities -> entities.map { it.toDomain() } }

    override suspend fun addExpense(expense: Expense) {
        withContext(Dispatchers.IO) {
            queries.insert(expense.amount, expense.category.name, expense.description)
        }
    }

    override suspend fun editExpense(expense: Expense) {
        withContext(Dispatchers.IO) {
            queries.update(expense.amount, expense.category.name, expense.description, expense.id)
        }
    }

    override suspend fun deleteExpense(expense: Expense) {
        withContext(Dispatchers.IO) {
            queries.delete(expense.id)
        }
    }

    override fun getCategories(): List<ExpenseCategory> = ExpenseCategory.entries
}

private fun ExpenseEntity.toDomain() = Expense(
    id = id,
    amount = amount,
    category = ExpenseCategory.valueOf(categoryName),
    description = description
)
