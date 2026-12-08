package com.jorgechavezrnd.kotlinmpproject.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.ElectricCar
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.FoodBank
import androidx.compose.material.icons.filled.House
import androidx.compose.material.icons.filled.PartyMode
import androidx.compose.material.icons.filled.ViewCozy
import androidx.compose.ui.graphics.vector.ImageVector
import com.jorgechavezrnd.kotlinmpproject.model.ExpenseCategory

val ExpenseCategory.icon: ImageVector
    get() = when (this) {
        ExpenseCategory.GROCERIES -> Icons.Default.FoodBank
        ExpenseCategory.PARTY -> Icons.Default.PartyMode
        ExpenseCategory.SNACKS -> Icons.Default.Fastfood
        ExpenseCategory.COFFEE -> Icons.Default.Coffee
        ExpenseCategory.CAR -> Icons.Default.ElectricCar
        ExpenseCategory.HOUSE -> Icons.Default.House
        ExpenseCategory.OTHER -> Icons.Default.ViewCozy
    }
