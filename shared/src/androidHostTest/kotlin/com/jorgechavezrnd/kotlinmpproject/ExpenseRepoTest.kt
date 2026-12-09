package com.jorgechavezrnd.kotlinmpproject

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.jorgechavezrnd.kotlinmpproject.data.ExpenseRepoImpl
import com.jorgechavezrnd.kotlinmpproject.database.ExpenseDatabase
import com.jorgechavezrnd.kotlinmpproject.model.Expense
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ExpenseRepoTest {
    private lateinit var driver: SqlDriver
    private lateinit var repo: ExpenseRepoImpl

    @BeforeTest
    fun setUp() {
        // Base de datos SQLite en memoria: cada test empieza con una base nueva
        // que ya incluye los 7 gastos de muestra del INSERT en Expense.sq
        driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        ExpenseDatabase.Schema.create(driver)
        repo = ExpenseRepoImpl(ExpenseDatabase(driver))
    }

    @AfterTest
    fun tearDown() {
        driver.close()
    }

    @Test
    fun expense_list_contains_sample_data() = runBlocking {
        // WHEN
        val expenses = repo.getAllExpenses().first()

        // THEN
        assertEquals(7, expenses.size)
    }

    @Test
    fun add_new_expense() = runBlocking {
        // GIVEN
        val newExpense = Expense(
            amount = 4.5,
            category = ExpenseCategory.CAR,
            description = "Combustible"
        )

        // WHEN
        repo.addExpense(newExpense)

        // THEN
        val expenses = repo.getAllExpenses().first()
        assertEquals(8, expenses.size)
        assertEquals(newExpense.copy(id = 8L), expenses.find { it.id == 8L })
    }

    @Test
    fun edit_expense() = runBlocking {
        // GIVEN
        val updatedExpense = Expense(
            id = 1L,
            amount = 8.0,
            category = ExpenseCategory.OTHER,
            description = "Ropa"
        )

        // WHEN
        repo.editExpense(updatedExpense)

        // THEN
        val expenses = repo.getAllExpenses().first()
        assertEquals(updatedExpense, expenses.find { it.id == 1L })
    }

    @Test
    fun delete_expense() = runBlocking {
        // GIVEN
        val expenseToDelete = repo.getAllExpenses().first().first { it.id == 1L }

        // WHEN
        repo.deleteExpense(expenseToDelete)

        // THEN
        val expenses = repo.getAllExpenses().first()
        assertEquals(6, expenses.size)
        assertNull(expenses.find { it.id == 1L })
    }

    @Test
    fun check_all_categories() {
        // GIVEN
        val allCategories = listOf(
            ExpenseCategory.GROCERIES,
            ExpenseCategory.PARTY,
            ExpenseCategory.SNACKS,
            ExpenseCategory.COFFEE,
            ExpenseCategory.CAR,
            ExpenseCategory.HOUSE,
            ExpenseCategory.OTHER
        )

        // WHEN
        val repoCategories = repo.getCategories()

        // THEN
        assertEquals(allCategories, repoCategories)
    }
}
