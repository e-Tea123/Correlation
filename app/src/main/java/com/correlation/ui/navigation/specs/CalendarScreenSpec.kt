package com.correlation.ui.navigation.specs

import android.util.Log
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import com.correlation.ui.home.HomeScreen
import com.correlation.ui.viewmodel.CalendarViewModel
import com.correlation.ui.viewmodel.CorrelationViewModelFactory
import com.correlation.ui.viewmodel.collectInLaunchedEffect

object CalendarScreenSpec: IScreenSpec {
    override val route = "home"
    override val arguments = emptyList<NamedNavArgument>()
    override fun buildRoute(vararg args: String?): String = route

    @Composable
    override fun Content(
        modifier: Modifier,
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry
    ) {
        val context = LocalContext.current

        val viewModel = ViewModelProvider(
            store = navBackStackEntry.viewModelStore,
            factory = CorrelationViewModelFactory(),
            defaultCreationExtras = CorrelationViewModelFactory.creationExtras(
                defaultCreationExtras = navBackStackEntry.defaultViewModelCreationExtras,
                context = context
            )
        )[CalendarViewModel::class]

        val (state, dispatcher, effects) = viewModel.use(navBackStackEntry)

        viewModel.effectFlow.collectInLaunchedEffect {
        }

        HomeScreen(
            onDayClick = {day, dayList ->
                Log.d("Correlation.CalendarScreenSpec", "dayClick run w/ arg: $day")
                navController.navigate("day/${day.toString()}")}
        )
    }

    @Composable
    override fun TopAppBarActions(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?
    ) {}

    @Composable
    override fun TopAppBarNav(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?
    ) {}

    @Composable
    override fun TopAppBarTitle(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?
    ) {
        Text("Calendar", color = Color.White)
    }
}

