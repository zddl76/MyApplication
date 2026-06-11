package com.example.myapplication.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = TaobaoOrange,
    onPrimary = SurfaceLight,
    primaryContainer = Orange20,
    onPrimaryContainer = TaobaoOrangeDark,
    secondary = TaobaoOrangeLight,
    onSecondary = SurfaceLight,
    secondaryContainer = Orange10,
    onSecondaryContainer = TaobaoOrangeDark,
    tertiary = TaobaoRed,
    onTertiary = SurfaceLight,
    background = BackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = BackgroundLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OnSurfaceVariantLight
)

private val DarkColors = darkColorScheme(
    primary = TaobaoOrangeLight,
    onPrimary = OnSurfaceLight,
    primaryContainer = TaobaoOrangeDark,
    onPrimaryContainer = Orange20,
    secondary = TaobaoOrange,
    onSecondary = OnSurfaceLight,
    secondaryContainer = TaobaoOrangeDark,
    onSecondaryContainer = Orange20,
    tertiary = TaobaoRed,
    onTertiary = OnSurfaceLight,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OnSurfaceVariantDark
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
