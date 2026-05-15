package com.nikigiri00058.taskmate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nikigiri00058.taskmate.ui.screen.DetailScreen
import com.nikigiri00058.taskmate.ui.screen.MainScreen
import com.nikigiri00058.taskmate.ui.screen.RecycleBinScreen

@Composable
fun SetupNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            MainScreen(navController)
        }
        composable ( route = Screen.FormBaru.route ) {
            DetailScreen(navController)
        }
        composable(route = Screen.RecycleBin.route) {
            RecycleBinScreen(navController)
        }
        composable (
            route = Screen.FormUbah.route,
            arguments = listOf(
                navArgument(KEY_ID_TUGAS) {type = NavType.LongType}
            )
        ){ navBackStackEntry ->
            val id = navBackStackEntry.arguments?.getLong(KEY_ID_TUGAS)
            DetailScreen(navController, id)

        }
    }
}