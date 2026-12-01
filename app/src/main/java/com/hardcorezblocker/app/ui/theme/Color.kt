package com.hardcorezblocker.app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppColors(
    val background: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val surfaceVariant: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val isDark: Boolean
)

val LightAppColors = AppColors(
    background = Color(0xFFF6F8FB),
    surface = Color(0xFFFFFFFF),
    surfaceElevated = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFEEF2F6),
    border = Color(0xFFE2E8F0),
    textPrimary = Color(0xFF0F172A),
    textSecondary = Color(0xFF475569),
    textMuted = Color(0xFF64748B),
    isDark = false
)

val DarkAppColors = AppColors(
    background = Color(0xFF0B0F17),
    surface = Color(0xFF111827),
    surfaceElevated = Color(0xFF161E2E),
    surfaceVariant = Color(0xFF1E293B),
    border = Color(0xFF263347),
    textPrimary = Color(0xFFF8FAFC),
    textSecondary = Color(0xFFCBD5E1),
    textMuted = Color(0xFF94A3B8),
    isDark = true
)

val LocalAppColors = staticCompositionLocalOf { LightAppColors }

val DarkBackground: Color
    @Composable get() = LocalAppColors.current.background

val DarkSurface: Color
    @Composable get() = LocalAppColors.current.surface

val DarkSurfaceElevated: Color
    @Composable get() = LocalAppColors.current.surfaceElevated

val DarkSurfaceVariant: Color
    @Composable get() = LocalAppColors.current.surfaceVariant

val DarkBorder: Color
    @Composable get() = LocalAppColors.current.border

val TextPrimary: Color
    @Composable get() = LocalAppColors.current.textPrimary

val TextSecondary: Color
    @Composable get() = LocalAppColors.current.textSecondary

val TextMuted: Color
    @Composable get() = LocalAppColors.current.textMuted

val PrimaryBlue = Color(0xFF0B6BCB)
val CyberBlue = Color(0xFF075985)
val AccentIndigo = Color(0xFF4F46E5)
val ShieldActive = Color(0xFF05875E)
val ShieldInactive = Color(0xFF94A3B8)
val DangerRed = Color(0xFFDC2626)
val WarningAmber = Color(0xFFC26308)
val PromoPurple = Color(0xFF7C3AED)
