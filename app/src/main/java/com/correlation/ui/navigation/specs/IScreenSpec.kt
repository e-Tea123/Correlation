package com.correlation.ui.navigation.specs

import androidx.compose.foundation.Image
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import com.correlation.R
import java.time.LocalDate

sealed interface IScreenSpec {
    companion object {
        val allScreens = IScreenSpec::class.sealedSubclasses.associate {
            it.objectInstance?.route to it.objectInstance
        }
        const val ROOT = "correlation"
        val startDestination = "day/${LocalDate.now()}"

        @Composable
        fun TopBar(navBackStackEntry: NavBackStackEntry?, navHost: NavHostController){
            val route = navBackStackEntry?.destination?.route ?: ""
            allScreens[route]?.TopAppBarContent(navHost, navBackStackEntry)
        }
    }

    val route: String
    val arguments: List<NamedNavArgument>
    fun buildRoute(vararg args: String?): String

    @Composable
    fun Content(
        modifier: Modifier,
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry
    )

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    private fun TopAppBarContent(navHost: NavHostController, navBackStackEntry: NavBackStackEntry?){
        TopAppBar(
            navigationIcon = {TopAppBarNav(navHost, navBackStackEntry)},
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Blue),
            title = {TopAppBarTitle(navHost, navBackStackEntry)},
            actions = {TopAppBarActions(navHost, navBackStackEntry)}
        )
    }

    @Composable
    abstract fun TopAppBarActions(navController: NavHostController, navBackStackEntry: NavBackStackEntry?)

    @Composable
    abstract fun TopAppBarNav(navController: NavHostController, navBackStackEntry: NavBackStackEntry?)

    @Composable
    abstract fun TopAppBarTitle(navController: NavHostController, navBackStackEntry: NavBackStackEntry?)
}
