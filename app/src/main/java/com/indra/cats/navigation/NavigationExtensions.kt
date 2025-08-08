package com.indra.cats.navigation

import androidx.navigation.NavBackStackEntry

fun NavBackStackEntry.getCatId(): String {
    return arguments?.getString(Screen.CAT_ID_ARG) 
        ?: throw IllegalArgumentException("Cat ID argument is missing")
}
