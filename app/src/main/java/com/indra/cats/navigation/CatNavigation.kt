package com.indra.cats.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Detail : Screen("detail/{catId}") {
        fun createRoute(catId: String) = "detail/$catId"
    }
    
    companion object {
        const val CAT_ID_ARG = "catId"
    }
}
