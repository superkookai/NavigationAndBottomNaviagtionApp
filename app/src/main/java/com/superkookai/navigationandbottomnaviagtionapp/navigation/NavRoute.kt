package com.superkookai.navigationandbottomnaviagtionapp.navigation

sealed class NavRoute(val path: String) {
    //sealed class: represent restricted class hierarchy
    //where a value can have one of the types from a limited set,
    //but cannot have any other type.

    object Home: NavRoute("home")
    object Profile: NavRoute("profile") {
        fun createRoute(id: Int, showDetails: Boolean) = "profile/$id/$showDetails"
    }
    object Settings: NavRoute("settings")
}
