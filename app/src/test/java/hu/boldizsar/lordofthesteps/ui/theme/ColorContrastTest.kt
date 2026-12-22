package hu.boldizsar.lordofthesteps.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertTrue
import org.junit.Test

/** Text must reach the WCAG AA contrast ratio (4.5:1) in both themes. */
class ColorContrastTest {
    @Test
    fun lightThemeTextIsReadable() = assertReadable(LightColors)

    @Test
    fun darkThemeTextIsReadable() = assertReadable(DarkColors)

    private fun assertReadable(colors: ColorScheme) {
        val pairs = with(colors) {
            mapOf(
                "primary" to (onPrimary to primary),
                "primary text on surface" to (primary to surface),
                "primaryContainer" to (onPrimaryContainer to primaryContainer),
                "secondary" to (onSecondary to secondary),
                "secondaryContainer" to (onSecondaryContainer to secondaryContainer),
                "tertiary" to (onTertiary to tertiary),
                "tertiaryContainer" to (onTertiaryContainer to tertiaryContainer),
                "background" to (onBackground to background),
                "surface" to (onSurface to surface),
                "surfaceVariant" to (onSurfaceVariant to surfaceVariant),
                "surfaceContainer" to (onSurfaceVariant to surfaceContainer),
                "surfaceContainerHighest" to (onSurface to surfaceContainerHighest),
                "inverseSurface" to (inverseOnSurface to inverseSurface),
            )
        }
        pairs.forEach { (name, pair) ->
            val ratio = contrast(pair.first, pair.second)
            assertTrue("$name: contrast is only $ratio", ratio >= 4.5f)
        }
    }

    private fun contrast(a: Color, b: Color): Float {
        val lighter = maxOf(a.luminance(), b.luminance())
        val darker = minOf(a.luminance(), b.luminance())
        return (lighter + 0.05f) / (darker + 0.05f)
    }
}
