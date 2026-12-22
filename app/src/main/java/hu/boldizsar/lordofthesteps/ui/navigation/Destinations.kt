package hu.boldizsar.lordofthesteps.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import hu.boldizsar.lordofthesteps.R
import kotlinx.serialization.Serializable

/** Type-safe navigation routes. */
sealed interface Destination

@Serializable
data object MapDestination : Destination

@Serializable
data object JourneyDestination : Destination

@Serializable
data object WaypointsDestination : Destination

@Serializable
data object TimeDestination : Destination

@Serializable
data object SettingsDestination : Destination

/** Tabs of the bottom navigation bar, in display order. */
enum class TopLevelTab(
    val destination: Destination,
    @param:StringRes val labelRes: Int,
    @param:DrawableRes val iconRes: Int,
) {
    Map(MapDestination, R.string.map_title, R.drawable.ic_map),
    Journey(JourneyDestination, R.string.journey_title, R.drawable.ic_journey),
    Waypoints(WaypointsDestination, R.string.waypoints_title, R.drawable.ic_waypoints),
    Time(TimeDestination, R.string.time_title, R.drawable.ic_time),
}
