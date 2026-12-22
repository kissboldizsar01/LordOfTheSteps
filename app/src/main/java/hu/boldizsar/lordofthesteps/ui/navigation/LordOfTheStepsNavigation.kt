package hu.boldizsar.lordofthesteps.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import hu.boldizsar.lordofthesteps.ui.journey.JourneyScreen
import hu.boldizsar.lordofthesteps.ui.map.MapScreen
import hu.boldizsar.lordofthesteps.ui.settings.SettingsScreen
import hu.boldizsar.lordofthesteps.ui.time.TimeScreen
import hu.boldizsar.lordofthesteps.ui.waypoints.WaypointsScreen

@Composable
fun LordOfTheStepsNavigation(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentTab = TopLevelTab.entries.firstOrNull { tab ->
        backStackEntry?.destination?.hasRoute(tab.destination::class) == true
    }

    Scaffold(
        bottomBar = {
            // Hidden on screens that are not tabs, such as the settings.
            if (currentTab != null) {
                BottomBar(currentTab = currentTab, onTabClick = navController::navigateToTab)
            }
        },
        // Each screen has its own Scaffold, which handles the remaining insets.
        contentWindowInsets = WindowInsets(0),
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MapDestination,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
        ) {
            composable<MapDestination> {
                MapScreen(
                    onSettingsClick = {
                        navController.navigate(SettingsDestination) { launchSingleTop = true }
                    },
                )
            }
            composable<JourneyDestination> { JourneyScreen() }
            composable<WaypointsDestination> { WaypointsScreen() }
            composable<TimeDestination> { TimeScreen() }
            composable<SettingsDestination> {
                SettingsScreen(
                    // Popping to the map keeps a double tap from emptying the back stack.
                    onBackClick = { navController.popBackStack(MapDestination, inclusive = false) },
                )
            }
        }
    }
}

@Composable
private fun BottomBar(currentTab: TopLevelTab, onTabClick: (TopLevelTab) -> Unit) {
    NavigationBar {
        TopLevelTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == currentTab,
                onClick = { onTabClick(tab) },
                // The visible label already names the tab for screen readers.
                icon = { Icon(painterResource(tab.iconRes), contentDescription = null) },
                label = { TabLabel(stringResource(tab.labelRes)) },
            )
        }
    }
}

/** Shrinks the label to one line, so a long word does not break in half at large font sizes. */
@Composable
private fun TabLabel(text: String) {
    Text(
        text = text,
        maxLines = 1,
        autoSize = TextAutoSize.StepBased(
            minFontSize = 8.sp,
            maxFontSize = LocalTextStyle.current.fontSize,
        ),
    )
}

private fun NavHostController.navigateToTab(tab: TopLevelTab) {
    navigate(tab.destination) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
