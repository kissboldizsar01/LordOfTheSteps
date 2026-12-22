package hu.boldizsar.lordofthesteps.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Brand colours from docs/SPEC.md, section 10. The map is light in both themes,
// so the route and the marker use these exact values regardless of the theme.
val TravelledRoute = Color(0xFF187A70)
val RemainingRoute = Color(0xFF7D7A76)
val JourneyMarker = Color(0xFFE89628)
val Paper = Color(0xFFFAF5E8)
val Ink = Color(0xFF3E322A)

private val DarkPaper = Color(0xFF1D1814)

internal val LightColors = lightColorScheme(
    primary = TravelledRoute,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC3E6E0),
    onPrimaryContainer = Color(0xFF07352F),
    inversePrimary = Color(0xFF84CFC4),
    secondary = Color(0xFF6B5A4C),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFE5DF),
    onSecondaryContainer = Color(0xFF123B36),
    tertiary = JourneyMarker,
    onTertiary = Color(0xFF2A1800),
    tertiaryContainer = Color(0xFFFFDDB4),
    onTertiaryContainer = Color(0xFF452B00),
    background = Paper,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE9E0CE),
    onSurfaceVariant = Color(0xFF5C4F44),
    surfaceTint = TravelledRoute,
    inverseSurface = Ink,
    inverseOnSurface = Paper,
    outline = RemainingRoute,
    outlineVariant = Color(0xFFD3C9B8),
    surfaceBright = Color(0xFFFFFBF2),
    surfaceDim = Color(0xFFDED7C7),
    surfaceContainerLowest = Color(0xFFFFFDF8),
    surfaceContainerLow = Color(0xFFF7F0E1),
    surfaceContainer = Color(0xFFF2EADA),
    surfaceContainerHigh = Color(0xFFECE4D3),
    surfaceContainerHighest = Color(0xFFE6DDCB),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF84CFC4),
    onPrimary = Color(0xFF003731),
    primaryContainer = Color(0xFF115C54),
    onPrimaryContainer = Color(0xFFC3E6E0),
    inversePrimary = TravelledRoute,
    secondary = Color(0xFFD8C3B1),
    onSecondary = Color(0xFF3B2E23),
    secondaryContainer = Color(0xFF2B4F49),
    onSecondaryContainer = Color(0xFFCFE5DF),
    tertiary = Color(0xFFF5B660),
    onTertiary = Color(0xFF452B00),
    tertiaryContainer = Color(0xFF633F00),
    onTertiaryContainer = Color(0xFFFFDDB4),
    background = DarkPaper,
    onBackground = Color(0xFFEDE3D3),
    surface = DarkPaper,
    onSurface = Color(0xFFEDE3D3),
    surfaceVariant = Color(0xFF4C4239),
    onSurfaceVariant = Color(0xFFD2C5B5),
    surfaceTint = Color(0xFF84CFC4),
    inverseSurface = Color(0xFFEDE3D3),
    inverseOnSurface = Ink,
    outline = Color(0xFF9B9185),
    outlineVariant = Color(0xFF4C4239),
    surfaceBright = Color(0xFF453D36),
    surfaceDim = DarkPaper,
    surfaceContainerLowest = Color(0xFF15110E),
    surfaceContainerLow = Color(0xFF25201B),
    surfaceContainer = Color(0xFF2A241F),
    surfaceContainerHigh = Color(0xFF352E28),
    surfaceContainerHighest = Color(0xFF403832),
)
