package com.example.fintee.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Centralized spacing tokens used across all screens and cards
object FinteeSpacing {
    val ScreenHorizontal = 16.dp
    val ScreenTop = 12.dp
    val ScreenBottom = 24.dp
    val SectionGap = 20.dp
    val CardPadding = 16.dp
    val ItemGap = 12.dp
}

// Soft sage-mint glow at the top transitioning into clean off-white
val FinteeAppBackground = Brush.verticalGradient(
    0.0f to Color(0xFFE4F0E8),  // Soft mint-sage tint behind the header
    0.28f to Color(0xFFF3F8F5), // Gentle fade through the balance area
    0.55f to Color(0xFFFAFAFA), // Clean off-white for lower cards
    1.0f to Color(0xFFF5F6F8)   // Subtle cool-gray base at the bottom
)

/**
 * Reusable root layout for all Fintee screens.
 * Applies the edge-to-edge gradient first, then consistent screen padding and section spacing.
 */
@Composable
fun FinteeScreenContainer(
    modifier: Modifier = Modifier,
    scrollable: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(
        start = FinteeSpacing.ScreenHorizontal,
        end = FinteeSpacing.ScreenHorizontal,
        top = FinteeSpacing.ScreenTop,
        bottom = FinteeSpacing.ScreenBottom
    ),
    content: @Composable ColumnScope.() -> Unit
) {
    val scrollModifier = if (scrollable) {
        Modifier.verticalScroll(rememberScrollState())
    } else {
        Modifier
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(brush = FinteeAppBackground) // 1. Edge-to-edge background first
            .then(scrollModifier)                    // 2. Scroll behavior
            .padding(contentPadding),                // 3. Inner content padding last
        verticalArrangement = Arrangement.spacedBy(FinteeSpacing.SectionGap),
        content = content
    )
}
