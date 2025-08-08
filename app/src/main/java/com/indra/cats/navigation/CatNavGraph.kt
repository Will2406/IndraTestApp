package com.indra.cats.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.indra.cats.feature.detail.DetailScreen
import com.indra.cats.feature.home.HomeScreen

@Composable
fun CatNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route
) {
    val navigationActions = remember(navController) {
        NavigationActions(navController)
    }
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onCatClick = navigationActions::navigateToDetail
            )
        }
        
        composable(Screen.Detail.route) { backStackEntry ->
            val catId = backStackEntry.getCatId()
            
            DetailScreen(
                catId = catId,
                onBackClick = navigationActions::navigateBack
            )
        }
    }
}
