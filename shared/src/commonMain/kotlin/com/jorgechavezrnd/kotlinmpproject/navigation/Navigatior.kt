package com.jorgechavezrnd.kotlinmpproject.navigation

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.jorgechavezrnd.kotlinmpproject.data.ExpenseManager
import com.jorgechavezrnd.kotlinmpproject.data.ExpenseRepoImpl
import com.jorgechavezrnd.kotlinmpproject.getColorsTheme
import com.jorgechavezrnd.kotlinmpproject.presentation.ExpensesViewModel
import com.jorgechavezrnd.kotlinmpproject.ui.ExpensesDetailScreen
import com.jorgechavezrnd.kotlinmpproject.ui.ExpensesScreen

@Composable
fun Navigation(navController: NavHostController, modifier: Modifier = Modifier) {
    val colors = getColorsTheme()
    // TODO: reemplazar por koinViewModel<ExpensesViewModel>() cuando se configure Koin
    val viewModel = viewModel { ExpensesViewModel(ExpenseRepoImpl(ExpenseManager)) }

    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        modifier = modifier.background(colors.backgroundColor)
    ) {
        composable<HomeRoute> {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            ExpensesScreen(uiState) { expense ->
                navController.navigate(ExpenseDetailRoute(id = expense.id))
            }
        }

        composable<ExpenseDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<ExpenseDetailRoute>()
            val expenseToEditOrAdd = route.id?.let { id -> viewModel.getExpenseWithID(id) }

            ExpensesDetailScreen(expenseToEdit = expenseToEditOrAdd, categoryList = viewModel.getCategories()) { expense ->
                if (expenseToEditOrAdd == null) {
                    viewModel.addExpense(expense)
                } else {
                    viewModel.editExpense(expense)
                }
                navController.popBackStack()
            }
        }
    }
}
