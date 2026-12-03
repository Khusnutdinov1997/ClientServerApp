package com.example.clientserver.navigation

sealed class Screen(
    val route: String
) {
    object Splash: Screen(route = "splash")
    object Welcome: Screen(route = "welcome")
    object Home: Screen(route = "home")
    object Details: Screen(
        route = "details/{heroId}"
    ){
        fun passHeroId(heroId: Int): String{
            return "details/$heroId"
        }
    }
    object Search: Screen(route = "search")
}