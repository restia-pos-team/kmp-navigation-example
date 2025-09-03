package org.example.project

import androidx.navigation.NavController

public class AppNavigatorImpl(
    private val navController: NavController,
): AppNavigator {
    public override fun goTo(route: AppRoute) {
        when (route) {
            AppRoute.Home -> { /* no-op */ }
            else -> navController.navigate(route)
        }
    }
}
