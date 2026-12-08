package com.jorgechavezrnd.kotlinmpproject.navigation

import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data class ExpenseDetailRoute(val id: Long? = null)
