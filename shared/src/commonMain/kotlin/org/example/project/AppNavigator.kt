package org.example.project

import kotlinx.serialization.Serializable

public interface AppNavigator {
    public fun goTo(route: AppRoute)
}

@Serializable
public sealed class AppRoute {
    @Serializable
    public data object Home: AppRoute()
    @Serializable
    public data class Detail1(val text: String): AppRoute()
    @Serializable
    public object Detail2: AppRoute()
}



