/*
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

@file:Suppress("FunctionName")

package com.metrolist.shared.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.materialkolor.PaletteStyle
import com.metrolist.shared.settings.ThemePaletteStyle
import com.metrolist.shared.ui.haptics.MetrolistHapticsProvider
import com.metrolist.shared.ui.settings.IosAppearanceProvider

val DefaultThemeColor = Color(0xFF0F172A)
val ArtworkFallbackSeedColor = Color(0xFF0F172A)

private val MinimalWhiteScheme =
    lightColorScheme(
        primary = Color(0xFF0F172A),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFF1F5F9),
        onPrimaryContainer = Color(0xFF0F172A),
        secondary = Color(0xFF334155),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFF1F5F9),
        onSecondaryContainer = Color(0xFF0F172A),
        tertiary = Color(0xFF475569),
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFF8FAFC),
        onTertiaryContainer = Color(0xFF0F172A),
        background = Color(0xFFFFFFFF),
        onBackground = Color(0xFF0F172A),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF0F172A),
        surfaceVariant = Color(0xFFF8FAFC),
        onSurfaceVariant = Color(0xFF64748B),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFAFAFA),
        surfaceContainer = Color(0xFFF8FAFC),
        surfaceContainerHigh = Color(0xFFF1F5F9),
        surfaceContainerHighest = Color(0xFFE2E8F0),
        outline = Color(0xFFCBD5E1),
        outlineVariant = Color(0xFFE2E8F0),
        error = Color(0xFFDC2626),
        onError = Color.White,
    )

fun parseThemeSeedColor(value: Long): Color = DefaultThemeColor

fun resolveThemeSeedColor(
    materialYouEnabled: Boolean,
    songArtworkColorsEnabled: Boolean,
    selectedThemeColor: Long,
    artworkSeedColor: Color?,
): Color = DefaultThemeColor

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MetrolistTheme(
    seedColor: Color = DefaultThemeColor,
    darkTheme: Boolean = false,
    pureBlack: Boolean = false,
    seedFromArtwork: Boolean = false,
    colorScheme: ColorScheme? = null,
    content: @Composable () -> Unit,
) {
    val motionScheme = remember { MotionScheme.expressive() }
    val animatedColorScheme = animateColorScheme(MinimalWhiteScheme, motionScheme)

    IosAppearanceProvider {
        MaterialExpressiveTheme(
            colorScheme = animatedColorScheme,
            typography = MetrolistTypography(),
            shapes = MetrolistShapes,
            motionScheme = motionScheme,
            content = { MetrolistHapticsProvider(content) },
        )
    }
}

@Composable
fun rememberDynamicColorScheme(
    seedColor: Color,
    isDark: Boolean,
    seedFromArtwork: Boolean = false,
): ColorScheme = MinimalWhiteScheme

fun themeColorScheme(
    seedColor: Color,
    isDark: Boolean,
    paletteStyle: ThemePaletteStyle,
    contrastLevel: Double = 0.0,
    seedFromArtwork: Boolean = false,
): ColorScheme = MinimalWhiteScheme

fun resolvePaletteStyle(
    paletteStyle: ThemePaletteStyle,
    seedColor: Color,
    seedFromArtwork: Boolean,
): PaletteStyle = PaletteStyle.Monochrome

fun shouldUseSystemDynamicColors(
    paletteStyle: ThemePaletteStyle,
    seedColor: Color,
): Boolean = false

fun ColorScheme.pureBlack() = MinimalWhiteScheme

expect class ThemeColorExtractor() {
    fun extractSeedColor(image: Any): Color
    fun isArtworkBright(image: Any): Boolean
}

fun Color.toHsv(): FloatArray = floatArrayOf(0f, 0f, 0.06f)

fun selectArtworkSeedColor(
    width: Int,
    height: Int,
    pixelAt: (x: Int, y: Int) -> Int,
): Color = DefaultThemeColor

internal fun isArtworkBright(argbPixels: List<Int>): Boolean = true

fun getGradientColors(accentColor: Color): List<Color> =
    listOf(Color(0xFFFFFFFF), Color(0xFFF8FAFC), Color(0xFFF1F5F9), Color(0xFFFFFFFF))

@Composable
fun rememberArtworkSeedColor(url: String?): Color? = DefaultThemeColor
