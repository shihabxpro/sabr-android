package com.shihab.sabr.ui.theme

import android.content.Context
import android.graphics.Typeface
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import com.shihab.sabr.model.AppLang
import com.shihab.sabr.model.ThemeMode

@Immutable
data class SabrPalette(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surfaceRaised: Color,
    val ink: Color,
    val muted: Color,
    val accent: Color,
    val accentInk: Color,
    val accentWash: Color,
    val accentLine: Color,
    val accentFaint: Color,
    val onAccent: Color,
    val line: Color,
    val lineSoft: Color,
    val track: Color,
    val danger: Color,
    val dangerStrong: Color,
    val dangerLine: Color,
    val dangerWash: Color,
    val dangerWashStrong: Color,
    val statusOk: Color,
    val statusOkLine: Color,
    val statusOkWash: Color,
    val statusBad: Color,
    val tabbar: Color
)

val LightSabrPalette = SabrPalette(
    isDark = false,
    bg = Color(0xFFF3F0E8),
    surface = Color(0xFFFBF9F4),
    surfaceRaised = Color(0xFFFFFDF8),
    ink = Color(0xFF1F2B28),
    muted = Color(0xFF5D6F69),
    accent = Color(0xFF2F6F62),
    accentInk = Color(0xFF24574D),
    accentWash = Color(0x1A2F6F62),
    accentLine = Color(0x422F6F62),
    accentFaint = Color(0x0F2F6F62),
    onAccent = Color(0xFFFDFBF6),
    line = Color(0x1F1F2B28),
    lineSoft = Color(0x141F2B28),
    track = Color(0x171F2B28),
    danger = Color(0xFFA9564D),
    dangerStrong = Color(0xFFC98F85),
    dangerLine = Color(0xFFD9AAA1),
    dangerWash = Color(0x12A9564D),
    dangerWashStrong = Color(0x21A9564D),
    statusOk = Color(0xFF3F7A5C),
    statusOkLine = Color(0x663F7A5C),
    statusOkWash = Color(0x123F7A5C),
    statusBad = Color(0xFFA2533F),
    tabbar = Color(0xF0FBF9F4)
)

val DarkSabrPalette = SabrPalette(
    isDark = true,
    bg = Color(0xFF121715),
    surface = Color(0xFF1A211E),
    surfaceRaised = Color(0xFF222B27),
    ink = Color(0xFFE7ECE9),
    muted = Color(0xFFA3B4AD),
    accent = Color(0xFF7CBFA9),
    accentInk = Color(0xFF9FD3C1),
    accentWash = Color(0x217CBFA9),
    accentLine = Color(0x527CBFA9),
    accentFaint = Color(0x147CBFA9),
    onAccent = Color(0xFF0F1613),
    line = Color(0x26E7ECE9),
    lineSoft = Color(0x17E7ECE9),
    track = Color(0x24E7ECE9),
    danger = Color(0xFFDDA093),
    dangerStrong = Color(0xFFE8B7AD),
    dangerLine = Color(0x70DDA093),
    dangerWash = Color(0x1ADDA093),
    dangerWashStrong = Color(0x2EDDA093),
    statusOk = Color(0xFF87C7A2),
    statusOkLine = Color(0x6687C7A2),
    statusOkWash = Color(0x1487C7A2),
    statusBad = Color(0xFFDDA093),
    tabbar = Color(0xF0141A17)
)

@Immutable
data class SabrFonts(
    val body: FontFamily,
    val display: FontFamily
)

val LocalSabrPalette = staticCompositionLocalOf { LightSabrPalette }
val LocalSabrFonts = staticCompositionLocalOf {
    SabrFonts(body = FontFamily.SansSerif, display = FontFamily.Serif)
}

private fun loadAssetFontFamily(context: Context, assetName: String, fallback: FontFamily): FontFamily {
    return try {
        val list = context.assets.list("fonts") ?: emptyArray()
        if (assetName in list) {
            FontFamily(Typeface.createFromAsset(context.assets, "fonts/$assetName"))
        } else {
            fallback
        }
    } catch (_: Exception) {
        fallback
    }
}

@Composable
fun SabrTheme(
    themeMode: ThemeMode,
    lang: AppLang,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val useDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> systemDark
    }
    val palette = if (useDark) DarkSabrPalette else LightSabrPalette
    val context = LocalContext.current

    val fonts = remember(lang) {
        val anek = loadAssetFontFamily(context, "AnekBangla.ttf", FontFamily.SansSerif)
        if (lang == AppLang.EN) {
            val dmSans = loadAssetFontFamily(context, "DMSans.ttf", FontFamily.SansSerif)
            val fraunces = loadAssetFontFamily(context, "Fraunces.ttf", FontFamily.Serif)
            SabrFonts(body = dmSans, display = fraunces)
        } else {
            SabrFonts(body = anek, display = anek)
        }
    }

    val colorScheme = if (useDark) {
        darkColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            background = palette.bg,
            onBackground = palette.ink,
            surface = palette.surface,
            onSurface = palette.ink,
            surfaceVariant = palette.surfaceRaised,
            onSurfaceVariant = palette.muted,
            error = palette.danger,
            outline = palette.line
        )
    } else {
        lightColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            background = palette.bg,
            onBackground = palette.ink,
            surface = palette.surface,
            onSurface = palette.ink,
            surfaceVariant = palette.surfaceRaised,
            onSurfaceVariant = palette.muted,
            error = palette.danger,
            outline = palette.line
        )
    }

    CompositionLocalProvider(
        LocalSabrPalette provides palette,
        LocalSabrFonts provides fonts
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content
        )
    }
}
