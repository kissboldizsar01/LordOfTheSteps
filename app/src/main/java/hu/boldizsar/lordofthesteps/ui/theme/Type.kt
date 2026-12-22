package hu.boldizsar.lordofthesteps.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily

private val Default = Typography()
private val TitleFont = FontFamily.Serif

/** Serif for headings, the system font for data and body text. */
internal val AppTypography = Default.copy(
    displayLarge = Default.displayLarge.copy(fontFamily = TitleFont),
    displayMedium = Default.displayMedium.copy(fontFamily = TitleFont),
    displaySmall = Default.displaySmall.copy(fontFamily = TitleFont),
    headlineLarge = Default.headlineLarge.copy(fontFamily = TitleFont),
    headlineMedium = Default.headlineMedium.copy(fontFamily = TitleFont),
    headlineSmall = Default.headlineSmall.copy(fontFamily = TitleFont),
    titleLarge = Default.titleLarge.copy(fontFamily = TitleFont),
)
