package com.jorgechavezrnd.kotlinmpproject.previews

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jorgechavezrnd.kotlinmpproject.data.ExpenseManager
import com.jorgechavezrnd.kotlinmpproject.presentation.ExpensesUiState
import com.jorgechavezrnd.kotlinmpproject.ui.AllExpensesHeader
import com.jorgechavezrnd.kotlinmpproject.ui.ExpenseAmount
import com.jorgechavezrnd.kotlinmpproject.ui.ExpensesItem
import com.jorgechavezrnd.kotlinmpproject.ui.ExpensesScreen
import com.jorgechavezrnd.kotlinmpproject.ui.ExpensesTotalHeader

@Preview(showBackground = true)
@Composable
private fun ExpensesTotalHeaderPreview() {
    Box(modifier = Modifier.padding(16.dp)) {
        ExpensesTotalHeader(total = 1028.8)
    }
}

@Preview(showBackground = true)
@Composable
private fun AllExpensesHeaderPreview() {
    Box(modifier = Modifier.padding(16.dp)) {
        AllExpensesHeader()
    }
}

@Preview(showBackground = true)
@Composable
private fun ExpensesItemPreview() {
    Box(modifier = Modifier.padding(8.dp)) {
        ExpensesItem(expense = ExpenseManager.fakeExpenseList[0], onExpenseClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun ExpensesScreenPreview() {
    ExpensesScreen(
        uiState = ExpensesUiState(
            expenses = ExpenseManager.fakeExpenseList,
            total = 1052.2
        ), onExpenseClick = {})
}

@Preview(showBackground = true)
@Composable
private fun ExpenseAmountPreview() {
    ExpenseAmount(priceContent = 12.0, onPriceChange = {}, keyboardController = LocalSoftwareKeyboardController.current)
}
