package com.superkookai.navigationandbottomnaviagtionapp.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavigationBar(navController: NavController) {
    //1. List of Nav bar item
    val navItems = listOf(NavItem.Home, NavItem.Profile, NavItem.Settings)
    //2. State of selected item
//    var selectedItem by rememberSaveable {
//        mutableStateOf(0)
//    }

    //Observe the current back stack entry to synchronous screen
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    var selectedItem = navItems.indexOfFirst { it.path == currentRoute }
    var selectedNavItem by rememberSaveable() {
        mutableStateOf(if (selectedItem >= 0) selectedItem else 0)
    }


    //3. Bottom Navigation
    NavigationBar {
        navItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItem == index,
                onClick = {
                    selectedNavItem = index

                    val route = if (item.path == NavRoute.Profile.path) {
                        NavRoute.Profile.path.plus("/1234/true")
                    } else {
                        item.path
                    }

                    navController.navigate(route) {
                        navController.graph.startDestinationRoute?.let {
                            route -> popUpTo(route) { saveState = true}
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                          },
                icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                label = { Text(item.title)}
            )
        }
    }
}
