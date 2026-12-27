package io.github.aedev.flow.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.aedev.flow.data.local.VideoDesign
import io.github.aedev.flow.data.local.VideoStyle

internal val LocalVideoDesign = staticCompositionLocalOf { VideoDesign() }
internal val LocalAppPalette = staticCompositionLocalOf<ColorScheme?> { null }

private fun VideoStyle.palette(): ThemeMode =
    when (this) {
        VideoStyle.EXPRESSIVE -> ThemeMode.LAVENDER_MIST
        VideoStyle.EDITORIAL -> ThemeMode.CREAM_LIGHT
        VideoStyle.NOTHING -> ThemeMode.DARK
        VideoStyle.SPATIAL -> ThemeMode.OCEAN_BLUE
        VideoStyle.NEO_BRUTAL -> ThemeMode.ROYAL_GOLD
        VideoStyle.CINEMA -> ThemeMode.TIDE
        VideoStyle.FUTURISTIC -> ThemeMode.MONOCHROME
        VideoStyle.FROSTED -> ThemeMode.NORDIC_HORIZON
        VideoStyle.LIQUID -> ThemeMode.TOKYO_NIGHT
        VideoStyle.AMOLED -> ThemeMode.COSMIC_VOID
        VideoStyle.ORIGINAL -> ThemeMode.SYSTEM
    }

internal fun VideoStyle.scheme(base: ColorScheme): ColorScheme {
    if (this == VideoStyle.ORIGINAL) return base
    val light = base.background.luminance() > 0.5f
    val variant =
        when {
            this == VideoStyle.AMOLED || base.background == AmoledBackground -> ThemeVariant.AMOLED
            light -> ThemeVariant.LIGHT
            else -> ThemeVariant.DARK
        }
    val pair = FlowPalettes.forMode(palette())
    val seed = if (variant == ThemeVariant.LIGHT) pair.light else pair.dark
    val colors =
        when (this) {
            VideoStyle.FUTURISTIC -> {
                if (light) {
                    seed.copy(background = Color(0xFFF1F2FA), surface = Color(0xFFFCFCFF), outline = Color(0xFFD6D7E3))
                } else {
                    seed.copy(background = Color(0xFF101117), surface = Color(0xFF1B1D27), outline = Color(0xFF414352))
                }
            }

            VideoStyle.NEO_BRUTAL -> {
                if (light) {
                    seed.copy(
                        primary = Color.Black,
                        onPrimary = Color.White,
                        secondary = Color(0xFF00555A),
                        background = Color(0xFFFFED66),
                        surface = Color(0xFFFFF7BA),
                        onSurface = Color.Black,
                        onSurfaceVariant = Color(0xFF393317),
                        outline = Color.Black,
                    )
                } else {
                    seed.copy(primary = Color(0xFFFFE841), onPrimary = Color.Black, secondary = Color(0xFF63ECF8))
                }
            }

            else -> {
                seed
            }
        }
    return colors.expand(variant).toColorScheme(variant)
}

internal fun VideoStyle.title(base: TextStyle): TextStyle =
    when (this) {
        VideoStyle.EDITORIAL -> base.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold)
        VideoStyle.NOTHING -> base.copy(fontFamily = FontFamily.Monospace, letterSpacing = 0.4.sp)
        VideoStyle.NEO_BRUTAL -> base.copy(fontWeight = FontWeight.Black, fontStyle = FontStyle.Italic)
        VideoStyle.CINEMA -> base.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = 0.5.sp)
        VideoStyle.EXPRESSIVE -> base.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.3).sp)
        VideoStyle.FUTURISTIC -> base.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.45).sp)
        VideoStyle.ORIGINAL -> base
        else -> base.copy(fontWeight = FontWeight.SemiBold)
    }

internal fun VideoStyle.corners(base: Shapes): Shapes {
    val radius =
        when (this) {
            VideoStyle.ORIGINAL -> return base
            VideoStyle.EDITORIAL, VideoStyle.NEO_BRUTAL -> 2
            VideoStyle.NOTHING -> 8
            VideoStyle.CINEMA, VideoStyle.AMOLED -> 12
            VideoStyle.SPATIAL, VideoStyle.FROSTED -> 22
            VideoStyle.FUTURISTIC -> 26
            VideoStyle.LIQUID -> 30
            VideoStyle.EXPRESSIVE -> 32
        }
    val large = if (this == VideoStyle.EXPRESSIVE) RoundedCornerShape(32.dp, 12.dp, 32.dp, 12.dp) else RoundedCornerShape(radius.dp)
    return base.copy(
        small = RoundedCornerShape((radius / 2).dp),
        medium = RoundedCornerShape((radius * 3 / 4).dp),
        large = large,
        extraLarge = RoundedCornerShape((radius + 4).dp),
    )
}

@Composable
internal fun VideoDesignTheme(
    design: VideoDesign,
    content: @Composable () -> Unit,
) {
    val style = design.style
    val base = MaterialTheme.colorScheme
    val type = MaterialTheme.typography
    val shapes = MaterialTheme.shapes
    val colors = remember(style, base) { style.scheme(base) }
    val extended = LocalExtendedColors.current
    val videoColors =
        remember(extended, colors, style) {
            if (style == VideoStyle.ORIGINAL) {
                extended
            } else {
                extended.copy(
                    textSecondary = colors.onSurfaceVariant,
                    border = colors.outlineVariant,
                    success = colors.tertiary,
                )
            }
        }
    val titles =
        remember(style, type) {
            if (style == VideoStyle.ORIGINAL) {
                type
            } else {
                type.copy(
                    titleSmall = style.title(type.titleSmall),
                    titleMedium = style.title(type.titleMedium),
                    titleLarge = style.title(type.titleLarge),
                    headlineSmall = style.title(type.headlineSmall),
                    headlineMedium = style.title(type.headlineMedium),
                    headlineLarge = style.title(type.headlineLarge),
                )
            }
        }
    CompositionLocalProvider(LocalVideoDesign provides design, LocalExtendedColors provides videoColors, LocalAppPalette provides base) {
        MaterialTheme(
            colorScheme = colors,
            typography = titles,
            shapes = remember(style, shapes) { style.corners(shapes) },
            content = content,
        )
    }
}
