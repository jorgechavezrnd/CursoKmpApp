package com.jorgechavezrnd.kotlinmpproject.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jorgechavezrnd.kotlinmpproject.domain.ExpenseRepository
import com.jorgechavezrnd.kotlinmpproject.model.Expense
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ExpensesUiState (
    val expenses: List<Expense> = emptyList(),
    val total: Double = 0.0
)

class ExpensesViewModel(private val repo: ExpenseRepository) : ViewModel() {

    val uiState: StateFlow<ExpensesUiState> = repo.getAllExpenses()
        .map { expenses -> ExpensesUiState(expenses, expenses.sumOf { it.amount }) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ExpensesUiState()
        )

    fun addExpense(expense: Expense) {
        viewModelScope.launch { repo.addExpense(expense) }
    }

    fun editExpense(expense: Expense) {
        viewModelScope.launch { repo.editExpense(expense) }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch { repo.deleteExpense(expense) }
    }

    fun getExpenseWithID(id: Long): Expense? =
        uiState.value.expenses.find { it.id == id }

    fun getCategories(): List<ExpenseCategory> = repo.getCategories()
}
