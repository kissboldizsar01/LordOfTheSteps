package hu.boldizsar.lordofthesteps.ui.settings

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import hu.boldizsar.lordofthesteps.R
import hu.boldizsar.lordofthesteps.ui.PlaceholderScreen

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    PlaceholderScreen(
        titleRes = R.string.settings_title,
        messageRes = R.string.settings_placeholder,
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_back),
                    contentDescription = stringResource(R.string.action_back),
                )
            }
        },
    )
}
