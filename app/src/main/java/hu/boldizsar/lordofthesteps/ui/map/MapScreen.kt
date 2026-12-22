package hu.boldizsar.lordofthesteps.ui.map

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import hu.boldizsar.lordofthesteps.R
import hu.boldizsar.lordofthesteps.ui.PlaceholderScreen

@Composable
fun MapScreen(onSettingsClick: () -> Unit) {
    PlaceholderScreen(
        titleRes = R.string.map_title,
        messageRes = R.string.map_placeholder,
        actions = {
            IconButton(onClick = onSettingsClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_settings),
                    contentDescription = stringResource(R.string.settings_title),
                )
            }
        },
    )
}
