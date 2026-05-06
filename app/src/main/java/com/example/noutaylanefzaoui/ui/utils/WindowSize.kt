package com.example.noutaylanefzaoui.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Stable
class WindowSizeClass(
    val widthClass: WidthClass,
    val heightClass: HeightClass
) {
    val isCompact: Boolean get() = widthClass == WidthClass.Compact
    val isMedium: Boolean get() = widthClass == WidthClass.Medium
    val isExpanded: Boolean get() = widthClass == WidthClass.Expanded
}

enum class WidthClass {
    Compact,   // Phone portrait (0-600dp)
    Medium,    // Phone landscape or small tablet (600-840dp)
    Expanded   // Large tablet (840+dp)
}

enum class HeightClass {
    Compact,   // Short screen
    Medium,    // Average screen
    Expanded   // Tall screen
}

@Composable
fun rememberWindowSizeClass(): WindowSizeClass {
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val screenHeightDp = configuration.screenHeightDp

    val widthClass = when {
        screenWidthDp < 600 -> WidthClass.Compact
        screenWidthDp < 840 -> WidthClass.Medium
        else -> WidthClass.Expanded
    }

    val heightClass = when {
        screenHeightDp < 480 -> HeightClass.Compact
        screenHeightDp < 900 -> HeightClass.Medium
        else -> HeightClass.Expanded
    }

    return remember {
        WindowSizeClass(widthClass, heightClass)
    }
}

// Adaptive grid columns based on screen size
@Composable
fun adaptiveGridColumns(): Int {
    val windowSizeClass = rememberWindowSizeClass()
    return when (windowSizeClass.widthClass) {
        WidthClass.Compact -> 2   // Phone: 2 columns
        WidthClass.Medium -> 3    // Tablet landscape: 3 columns
        WidthClass.Expanded -> 4  // Large tablet: 4 columns
    }
}

// Adaptive card height based on screen size
@Composable
fun adaptiveCardHeight(): Dp {
    val windowSizeClass = rememberWindowSizeClass()
    return when (windowSizeClass.widthClass) {
        WidthClass.Compact -> 140.dp
        WidthClass.Medium -> 160.dp
        WidthClass.Expanded -> 180.dp
    }
}