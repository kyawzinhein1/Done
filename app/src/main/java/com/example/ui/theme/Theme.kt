package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MoneyDarkColorScheme = darkColorScheme(
    primary = PrimaryIndigo,
    onPrimary = TextPrimary,
    primaryContainer = PrimaryIndigoBg,
    onPrimaryContainer = TextPrimary,
    secondary = IncomeGreen,
    onSecondary = TextPrimary,
    secondaryContainer = IncomeGreenBg,
    onSecondaryContainer = TextPrimary,
    tertiary = ExpenseRed,
    onTertiary = TextPrimary,
    tertiaryContainer = ExpenseRedBg,
    onTertiaryContainer = TextPrimary,
    background = DarkBackground,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkCardSurface,
    onSurfaceVariant = TextSecondary,
    outline = DarkCardBorder
)

@Composable
fun MoneyManagerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MoneyDarkColorScheme,
        typography = Typography,
        content = content
    )
}
