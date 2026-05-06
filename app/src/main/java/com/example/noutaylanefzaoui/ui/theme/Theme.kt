package com.example.noutaylanefzaoui.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// Warm Earth Tones
val Sand = Color(0xFFE8D5B7)
val Terracotta = Color(0xFFD4845A)
val OliveGreen = Color(0xFF6B8E5A)
val WarmBrown = Color(0xFF8B5E3C)
val DeepTerracotta = Color(0xFFB85C3A)

// Mediterranean Blue accents
val MediterraneanBlue = Color(0xFF2A7FAA)
val DeepBlue = Color(0xFF1A5276)
val SkyBlue = Color(0xFF5DADE2)

// Neutrals
val Cream = Color(0xFFFDF5E6)
val WarmGray = Color(0xFFD4C5B0)
val DarkEarth = Color(0xFF3E2723)

private val LightColorScheme = lightColorScheme(
    primary = MediterraneanBlue,
    onPrimary = Color.White,
    primaryContainer = SkyBlue,
    onPrimaryContainer = DeepBlue,
    secondary = Terracotta,
    onSecondary = Color.White,
    secondaryContainer = Sand,
    onSecondaryContainer = WarmBrown,
    tertiary = OliveGreen,
    onTertiary = Color.White,
    background = Cream,
    onBackground = DarkEarth,
    surface = Color.White,
    onSurface = DarkEarth,
    surfaceVariant = Sand,
    onSurfaceVariant = WarmBrown,
    error = Color(0xFFBA1A1A),
    onError = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    primary = SkyBlue,
    onPrimary = DeepBlue,
    primaryContainer = DeepBlue,
    onPrimaryContainer = SkyBlue,
    secondary = Sand,
    onSecondary = WarmBrown,
    secondaryContainer = Terracotta,
    onSecondaryContainer = Sand,
    tertiary = OliveGreen,
    onTertiary = Color.White,
    background = DarkEarth,
    onBackground = Cream,
    surface = WarmBrown,
    onSurface = Cream,
    surfaceVariant = WarmBrown,
    onSurfaceVariant = Sand,
    error = Color(0xFFFFB4AB),
    onError = DarkEarth,
)

@Composable
fun NoutaylaNefzaouiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}