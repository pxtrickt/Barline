package com.example.barline.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val darkColorScheme = AppColorScheme(
    background = DarkBackground,
    onBackground = DarkOnSurface,
    primary = ElectricPurple80,
    onPrimary = DarkSurface,
    secondary = NeonCyan80,
    onSecondary = DarkSurface,
    error = NeonMagenta80,
    onError = DarkSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    outline = Color(0xFF334155)
)

private val lightColorScheme = AppColorScheme(
    background = LightBackground,
    onBackground = LightOnSurface,
    primary = ElectricPurple40,
    onPrimary = LightSurface,
    secondary = NeonCyan40,
    onSecondary = LightSurface,
    error = NeonMagenta40,
    onError = LightSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    outline = Color(0xFFCBD5E1)
)

private val typography = AppTypography(
    titleLarge = TextStyle(
        fontFamily = swanseaFont,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = swanseaFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp
    ),
    titleSmall = TextStyle(
        fontFamily = swanseaFont,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    body = TextStyle(
        fontFamily = timeburnerFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp
    ),
    labelLarge = TextStyle(
        fontFamily = timeburnerFont,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = timeburnerFont,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    ),
    labelSmall = TextStyle(
        fontFamily = timeburnerFont,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
)

private val shape = AppShape(
    container = RoundedCornerShape(12.dp),
    button = RoundedCornerShape(50.dp)
)

private val size = AppSize(
    small = 4.dp,
    medium = 8.dp,
    large = 16.dp
)

@Composable
fun BarlineTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) darkColorScheme else lightColorScheme

    val materialColorScheme = if (darkTheme) {
        darkColorScheme(
            primary = darkColorScheme.primary,
            onPrimary = darkColorScheme.onPrimary,
            secondary = darkColorScheme.secondary,
            onSecondary = darkColorScheme.onSecondary,
            background = darkColorScheme.background,
            onBackground = darkColorScheme.onBackground,
            surface = darkColorScheme.surface,
            onSurface = darkColorScheme.onSurface,
            error = darkColorScheme.error,
            onError = darkColorScheme.onError,
            outline = darkColorScheme.outline
        )
    } else {
        lightColorScheme(
            primary = lightColorScheme.primary,
            onPrimary = lightColorScheme.onPrimary,
            secondary = lightColorScheme.secondary,
            onSecondary = lightColorScheme.onSecondary,
            background = lightColorScheme.background,
            onBackground = lightColorScheme.onBackground,
            surface = lightColorScheme.surface,
            onSurface = lightColorScheme.onSurface,
            error = lightColorScheme.error,
            onError = lightColorScheme.onError,
            outline = lightColorScheme.outline
        )
    }

    MaterialTheme(
        colorScheme = materialColorScheme
    ) {
        CompositionLocalProvider(
            LocalAppColorScheme provides colorScheme,
            LocalAppTypography provides typography,
            LocalAppShape provides shape,
            LocalAppSize provides size,
            content = content
        )
    }
}

object AppTheme {

    val colorScheme: AppColorScheme
        @Composable
        get() = LocalAppColorScheme.current

    val typography: AppTypography
        @Composable
        get() = LocalAppTypography.current

    val shape: AppShape
        @Composable
        get() = LocalAppShape.current

    val size: AppSize
        @Composable
        get() = LocalAppSize.current
}
