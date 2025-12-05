package com.lcermeno.reddit.baseproject.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.lcermeno.reddit.baseproject.presentation.DetailScreen
import com.lcermeno.reddit.baseproject.presentation.MainScreen
import com.lcermeno.reddit.baseproject.presentation.MainViewModel
import com.lcermeno.reddit.baseproject.routes.Route

@Composable
fun AppNavDisplay(mainViewModel: MainViewModel = hiltViewModel()) {

    val backStack = rememberNavBackStack(Route.Main)

    val entryProvider= entryProvider<NavKey>{
        entry <Route.Main>{
            MainScreen(
                mainViewModel = mainViewModel,
                onCharacterClick = { character ->
                    backStack.add(Route.Detail(character))
                }
            )
        }

        entry <Route.Detail>{ character ->
            DetailScreen(character = character.character)
        }
    }

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider,
        onBack = { backStack.removeLastOrNull() }
    )
}