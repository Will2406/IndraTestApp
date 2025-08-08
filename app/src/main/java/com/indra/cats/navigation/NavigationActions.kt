package com.indra.cats.navigation

import androidx.navigation.NavHostController

class NavigationActions(private val navController: NavHostController) {
    
    fun navigateToDetail(catId: String) {
        navController.navigate(Screen.Detail.createRoute(catId))
    }
    
    fun navigateBack() {
        navController.popBackStack()
    }

}
