package org.example.project

public class HomePresenter(
    private val navigator: AppNavigator,
) {
    public fun onAction(action: Action) {
        when (action) {
            is Action.NavigateToDetail1 ->
                navigator.goTo(AppRoute.Detail1(action.text))
            Action.NavigateToDetail2 ->
                navigator.goTo(AppRoute.Detail2)
        }
    }

    public sealed class Action {
        public data class NavigateToDetail1(val text: String) : Action()
        public data object NavigateToDetail2 : Action()
    }
}