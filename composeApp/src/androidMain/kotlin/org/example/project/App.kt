package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround,
        ) {
            AppNavHost()
        }
    }
}

@Composable
private fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Home
    ) {
        composable<AppRoute.Home> { backStackEntry ->
            val presenter = remember {
                HomePresenter(
                    navigator = AppNavigatorImpl(navController)
                )
            }

            HomeView(presenter = presenter)
        }
        composable<AppRoute.Detail1> { backStackEntry ->
            val route = backStackEntry.toRoute<AppRoute.Detail1>()

            Detail1View(text = route.text)
        }
        composable<AppRoute.Detail2> { backStackEntry ->
            Detail2View()
        }
    }
}

@Composable
private fun HomeView(
    presenter: HomePresenter,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Button(onClick = {
            presenter.onAction(HomePresenter.Action.NavigateToDetail1("Navigating from Android"))
        }) {
            Text("Destination 1")
        }

        Button(onClick = {
            presenter.onAction(HomePresenter.Action.NavigateToDetail2)
        }) {
            Text("Destination 2")
        }
    }
}

@Composable
private fun Detail1View(
    text: String
) {
    Text(text = text)
}

@Composable
private fun Detail2View() {
    Text(text = "Destination 2")
}