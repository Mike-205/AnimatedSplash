package io.github.mike205.animatedsplash.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import io.github.mike205.animatedsplash.R

@OptIn(ExperimentalTextApi::class)
private fun jakarta(weight: FontWeight) = Font(
    resId = R.font.plusjakartasans_variablefont_wght,
    weight = weight,
    variationSettings = FontVariation.Settings(weight,FontStyle.Normal
    )
)

val PlusJakartaSans =
    FontFamily(
        jakarta(FontWeight.Normal),
        jakarta(FontWeight.Medium),
        jakarta(FontWeight.SemiBold),
        jakarta(FontWeight.Bold),
        jakarta(FontWeight.ExtraBold)
    )

private val defaults = Typography()

// Set of Material typography styles to start with
val AppTypography = Typography(
    displayLarge = defaults.displayLarge.copy(fontFamily = PlusJakartaSans),
    displayMedium = defaults.displayMedium.copy(fontFamily = PlusJakartaSans),
    displaySmall = defaults.displaySmall.copy(fontFamily = PlusJakartaSans),
    headlineLarge = defaults.headlineLarge.copy(fontFamily = PlusJakartaSans),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = PlusJakartaSans),
    headlineSmall = defaults.headlineSmall.copy(fontFamily = PlusJakartaSans),
    titleLarge = defaults.titleLarge.copy(fontFamily = PlusJakartaSans),
    titleMedium = defaults.titleMedium.copy(fontFamily = PlusJakartaSans),
    titleSmall = defaults.titleSmall.copy(fontFamily = PlusJakartaSans),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = PlusJakartaSans),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = PlusJakartaSans),
    bodySmall = defaults.bodySmall.copy(fontFamily = PlusJakartaSans),
    labelLarge = defaults.labelLarge.copy(fontFamily = PlusJakartaSans),
    labelMedium = defaults.labelMedium.copy(fontFamily = PlusJakartaSans),
    labelSmall = defaults.labelSmall.copy(fontFamily = PlusJakartaSans),
)