package com.correlation.ui.navigation.specs

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.media3.common.Format
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.correlation.R
import com.correlation.ui.home.HomeScreen
import com.correlation.ui.viewmodel.CalendarViewModel
import com.correlation.ui.viewmodel.CorrelationViewModelFactory
import com.correlation.ui.viewmodel.collectInLaunchedEffect
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char


object DayScreenSpec: IScreenSpec {
    const val ARG_DAY = "day"
    override val route = buildFullRoute(ARG_DAY)
    override val arguments: List<NamedNavArgument> = listOf(
        navArgument("day") {
            type = NavType.StringType
        }
    )

    override fun buildRoute(vararg args: String?): String = buildFullRoute(args[0] ?: ARG_DAY)

    private fun buildFullRoute(argVal: String): String {
        var fullRoute = "day"
        if (argVal == ARG_DAY) {
            fullRoute += "/{$argVal}"
        } else {
            fullRoute += "/$argVal"
        }
        return fullRoute
    }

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

        val argDayString = navController.currentBackStackEntry
            ?.arguments
            ?.getString("day")

        //Load arg 'day' into state, trigger corresponding operations
        LaunchedEffect(Unit) {
            Log.d("Correlation.DayScreenSpec", "DayScreenSpec launched w/ arg: $argDayString")
        }

        Text("DAY SCREEN",
            fontSize = 32.sp)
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
    ) {
        IconButton(onClick = {navController.navigate(CalendarScreenSpec.route)}){
            Image(
                painter = painterResource(id = R.drawable.arrow_back),
                contentDescription = stringResource(id = R.string.menu_back_desc),
                colorFilter = ColorFilter.tint(color=Color.White)
            )
        }
    }

    @Composable
    override fun TopAppBarTitle(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?
    ) {
        Text(
            LocalDate.parse(
                navBackStackEntry?.arguments?.getString("day") ?: ""
            ).format(
                LocalDate.Format {
                monthName(MonthNames.ENGLISH_ABBREVIATED)
                char(' ')
                day()
            }),
            color = Color.White)
    }
}