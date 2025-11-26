package com.superkookai.navigationandbottomnaviagtionapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import com.superkookai.navigationandbottomnaviagtionapp.screens.HomeScreen
import com.superkookai.navigationandbottomnaviagtionapp.screens.ProfileScreen
import com.superkookai.navigationandbottomnaviagtionapp.screens.SettingsScreen

@Composable
fun NavGraph(navController: NavHostController) {
    //Use navController to navigate to composable screens defined in NavGraph
    //NavHost act as a container for the hosting the NavGraph
    NavHost(
        navController = navController,
        startDestination = NavRoute.Home.path
    ) {
        addHomeScreen(navController, this)
        addProfileScreen(navController, this)
        addSettingsScreen(navController, this)

    }
}

fun addHomeScreen(
    navController: NavHostController,
    navGraphBuilder: NavGraphBuilder
) {
    //navGraphBuilder define composable route
    navGraphBuilder.composable (
        route = NavRoute.Home.path
    ) {
        HomeScreen(
            navigateToProfile = { id, showDetails ->
                navController.navigate(NavRoute.Profile.createRoute(id, showDetails))
            },
            navigateToSettings = {
                navController.navigate(NavRoute.Settings.path)
            }
        )
    }
}

fun addProfileScreen(
    navController: NavHostController,
    navGraphBuilder: NavGraphBuilder
) {
    navGraphBuilder.composable(
        route = NavRoute.Profile.path.plus("/{id}/{showDetails}"),
        arguments = listOf(
            navArgument("id") {
                type = NavType.IntType
                defaultValue = 123
            },
            navArgument("showDetails") {
                type = NavType.BoolType
                defaultValue = false
            },
        )
    ) { navBackStackEntry ->
        val args = navBackStackEntry.arguments
        ProfileScreen(
            id = args?.getInt("id")!!,
            showDetails = args.getBoolean("showDetails"),
            navigateToSettings = {
                navController.navigate(NavRoute.Settings.path)
            }
        )
    }
}

fun addSettingsScreen(
    navController: NavHostController,
    navGraphBuilder: NavGraphBuilder
) {
    navGraphBuilder.composable(
        route = NavRoute.Settings.path
    ) {
        SettingsScreen(
            navigateToHome = { navController.navigate(NavRoute.Home.path) }
        )
    }
}
