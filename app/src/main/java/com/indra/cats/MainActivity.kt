package com.indra.cats

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.indra.cats.navigation.CatNavGraph
import com.indra.cats.ui.theme.IndraAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IndraAppTheme {
                val navController = rememberNavController()
                
                CatNavGraph(navController = navController)
            }
        }
    }
}