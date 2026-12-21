package com.mtfuji.sakura.m3compose.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class Spacing(
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 20.dp,
    val xxl: Dp = 24.dp
)

@Immutable
data class SpacingExtended(
    val xxxl: Dp = 28.dp,
    val xxxxl: Dp = 32.dp,
    val xxxxxl: Dp = 36.dp,
    val xxxxxxl: Dp = 40.dp
)

@Immutable
data class Radii(
    val sm: Dp = 4.dp,
    val md: Dp = 8.dp,
    val lg: Dp = 12.dp,
    val xl: Dp = 16.dp
)

@Immutable
data class AppDimens(
    val spacing: Spacing = Spacing(),
    val spacingExtended: SpacingExtended = SpacingExtended(),
    val radii: Radii = Radii()
)
