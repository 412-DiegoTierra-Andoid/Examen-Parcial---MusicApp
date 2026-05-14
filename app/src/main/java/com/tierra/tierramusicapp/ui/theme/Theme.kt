package com.tierra.tierramusicapp.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val AppColorScheme = lightColorScheme(
    primary          = AppPurple,
    onPrimary        = AppTextLight,
    primaryContainer = AppPurpleMedium,
    secondary        = AppPurpleDark,
    onSecondary      = AppTextLight,
    background       = AppBackground,
    onBackground     = AppTextPrimary,
    surface          = AppSurface,
    onSurface        = AppTextPrimary,
    surfaceVariant   = AppSurfaceAlt,
    outline          = AppDivider
)

@Composable
fun TierraMusicAppTheme(content: @Composable () -> Unit) {
    val colorScheme = AppColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = AppHeaderStart.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}
