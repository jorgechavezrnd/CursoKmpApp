package com.jorgechavezrnd.kotlinmpproject

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.jorgechavezrnd.kotlinmpproject.data.TitleTopBarTypes
import com.jorgechavezrnd.kotlinmpproject.navigation.ExpenseDetailRoute
import com.jorgechavezrnd.kotlinmpproject.navigation.Navigation

@Composable
@Preview
fun App() {
    val colors = getColorsTheme()

    AppTheme {
        val navController = rememberNavController()
        val titleTopBar = getTitleTopAppBar(navController)
        val isEditOrAddExpenses = titleTopBar != TitleTopBarTypes.DASHBOARD.value

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = colors.backgroundColor,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = titleTopBar,
                            fontSize = 25.sp,
                            color = colors.textColor
                        )
                    },
                    navigationIcon = {
                        if (isEditOrAddExpenses) {
                            IconButton(
                                onClick = {
                                    navController.popBackStack()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    tint = colors.textColor,
                                    contentDescription = "Back arrow icon"
                                )
                            }
                        } else {
                            Icon(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                imageVector = Icons.Default.Apps,
                                tint = colors.textColor,
                                contentDescription = "Dashboard icon"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colors.backgroundColor,
                        scrolledContainerColor = colors.backgroundColor
                    )
                )
            },
            floatingActionButton = {
                if (!isEditOrAddExpenses) {
                    FloatingActionButton(
                        modifier = Modifier.padding(8.dp),
                        onClick = {
                            navController.navigate(ExpenseDetailRoute())
                        },
                        shape = RoundedCornerShape(50),
                        containerColor = colors.addIconColor,
                        contentColor = Color.White
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            tint = Color.White,
                            contentDescription = "Floating Icon"
                        )
                    }
                }
            }
        ) { paddingValues ->
            Navigation(navController, modifier = Modifier.padding(paddingValues))
        }
    }
}

@Composable
fun getTitleTopAppBar(navController: NavHostController): String {
    val backStackEntry = navController.currentBackStackEntryAsState().value

    val isOnDetail = backStackEntry?.destination?.hasRoute<ExpenseDetailRoute>() == true
    if (!isOnDetail) {
        return TitleTopBarTypes.DASHBOARD.value
    }

    val id = backStackEntry.toRoute<ExpenseDetailRoute>().id
    return if (id != null) TitleTopBarTypes.EDIT.value else TitleTopBarTypes.ADD.value
}
