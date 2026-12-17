package com.shihab.sabr.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shihab.sabr.R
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
    val tabbar: Color,
    val gold: Color,
    val goldWash: Color,
    val goldLine: Color
)

val LocalSabrReducedMotion = staticCompositionLocalOf { false }

val LightSabrPalette = SabrPalette(
    isDark = false,
    bg = Color(0xFFF3F0E8),
    surface = Color(0xFFFBF9F4),
    surfaceRaised = Color(0xFFFFFEFB),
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
    tabbar = Color(0xF0FBF9F4),
    gold = Color(0xFFB4843F),
    goldWash = Color(0x22B4843F),
    goldLine = Color(0x5CB4843F)
)

val DarkSabrPalette = SabrPalette(
    isDark = true,
    bg = Color(0xFF121715),
    surface = Color(0xFF1A211E),
    surfaceRaised = Color(0xFF232C27),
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
    tabbar = Color(0xF0141A17),
    gold = Color(0xFFE3BE86),
    goldWash = Color(0x26E3BE86),
    goldLine = Color(0x6BE3BE86)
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

private val AnekBangla = FontFamily(
    Font(R.font.anek_bangla, FontWeight.W300),
    Font(R.font.anek_bangla, FontWeight.W400),
    Font(R.font.anek_bangla, FontWeight.W500),
    Font(R.font.anek_bangla, FontWeight.W600),
    Font(R.font.anek_bangla, FontWeight.W700),
    Font(R.font.anek_bangla, FontWeight.W800)
)

private val DmSans = FontFamily(
    Font(R.font.dm_sans, FontWeight.W300),
    Font(R.font.dm_sans, FontWeight.W400),
    Font(R.font.dm_sans, FontWeight.W500),
    Font(R.font.dm_sans, FontWeight.W600),
    Font(R.font.dm_sans, FontWeight.W700)
)

private val NotoSerifBengali = FontFamily(
    Font(R.font.noto_serif_bengali, FontWeight.W400),
    Font(R.font.noto_serif_bengali, FontWeight.W500),
    Font(R.font.noto_serif_bengali, FontWeight.W600),
    Font(R.font.noto_serif_bengali, FontWeight.W700),
    Font(R.font.noto_serif_bengali, FontWeight.W800),
    Font(R.font.noto_serif_bengali, FontWeight.W900)
)

private val Fraunces = FontFamily(
    Font(R.font.fraunces, FontWeight.W400),
    Font(R.font.fraunces, FontWeight.W500),
    Font(R.font.fraunces, FontWeight.W600),
    Font(R.font.fraunces, FontWeight.W700),
    Font(R.font.fraunces, FontWeight.W900)
)

val SabrShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

private fun sabrTypography(body: FontFamily, display: FontFamily): Typography {
    val base = Typography()
    return base.copy(
        displayLarge = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.Black,
            fontSize = 68.sp,
            lineHeight = 72.sp,
            letterSpacing = (-1).sp
        ),
        displayMedium = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 54.sp,
            lineHeight = 58.sp,
            letterSpacing = (-0.6).sp
        ),
        displaySmall = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.Bold,
            fontSize = 44.sp,
            lineHeight = 48.sp,
            letterSpacing = (-0.4).sp
        ),
        headlineLarge = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 36.sp,
            lineHeight = 42.sp
        ),
        headlineMedium = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            lineHeight = 36.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = display,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            lineHeight = 32.sp
        ),
        titleLarge = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp,
            lineHeight = 28.sp
        ),
        titleMedium = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 22.sp
        ),
        titleSmall = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 26.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 22.sp
        ),
        bodySmall = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Normal,
            fontSize = 13.sp,
            lineHeight = 20.sp
        ),
        labelLarge = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.2.sp
        ),
        labelMedium = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.4.sp
        ),
        labelSmall = TextStyle(
            fontFamily = body,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp
        )
    )
}

private fun sabrLightScheme(p: SabrPalette) = lightColorScheme(
    primary = p.accent,
    onPrimary = p.onAccent,
    primaryContainer = Color(0xFFCDE4DB),
    onPrimaryContainer = Color(0xFF123A32),
    inversePrimary = Color(0xFF8FCBB8),
    secondary = Color(0xFF57685F),
    onSecondary = Color(0xFFFBF9F4),
    secondaryContainer = Color(0xFFDEE9E3),
    onSecondaryContainer = Color(0xFF1A2A24),
    tertiary = Color(0xFF8A6A48),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF1E2CE),
    onTertiaryContainer = Color(0xFF37281A),
    background = p.bg,
    onBackground = p.ink,
    surface = p.surface,
    onSurface = p.ink,
    surfaceVariant = Color(0xFFE7E2D6),
    onSurfaceVariant = p.muted,
    surfaceTint = p.accent,
    inverseSurface = Color(0xFF2A342F),
    inverseOnSurface = Color(0xFFF2EFE7),
    error = Color(0xFFA2533F),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF6DED8),
    onErrorContainer = Color(0xFF3D130C),
    outline = Color(0xFF8B9791),
    outlineVariant = Color(0xFFD8D2C5),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFBF9F4),
    surfaceDim = Color(0xFFE5E0D4),
    surfaceContainer = Color(0xFFF0ECE2),
    surfaceContainerHigh = Color(0xFFEAE5DA),
    surfaceContainerHighest = Color(0xFFE3DDD0),
    surfaceContainerLow = Color(0xFFF6F2E9),
    surfaceContainerLowest = Color(0xFFFFFEFB)
)

private fun sabrDarkScheme(p: SabrPalette) = darkColorScheme(
    primary = p.accent,
    onPrimary = p.onAccent,
    primaryContainer = Color(0xFF2C5449),
    onPrimaryContainer = Color(0xFFC9ECE0),
    inversePrimary = Color(0xFF2F6F62),
    secondary = Color(0xFFB4C7BE),
    onSecondary = Color(0xFF1D2A25),
    secondaryContainer = Color(0xFF33463E),
    onSecondaryContainer = Color(0xFFDCEAE3),
    tertiary = Color(0xFFDDBE97),
    onTertiary = Color(0xFF2E2115),
    tertiaryContainer = Color(0xFF4A3726),
    onTertiaryContainer = Color(0xFFF7E3CC),
    background = p.bg,
    onBackground = p.ink,
    surface = p.surface,
    onSurface = p.ink,
    surfaceVariant = Color(0xFF3A4540),
    onSurfaceVariant = p.muted,
    surfaceTint = p.accent,
    inverseSurface = Color(0xFFE7ECE9),
    inverseOnSurface = Color(0xFF1A211E),
    error = Color(0xFFDDA093),
    onError = Color(0xFF2C0F0A),
    errorContainer = Color(0xFF5A241A),
    onErrorContainer = Color(0xFFF8DCD5),
    outline = Color(0xFF87948E),
    outlineVariant = Color(0xFF3D4843),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF2A342F),
    surfaceDim = Color(0xFF121715),
    surfaceContainer = Color(0xFF1E2622),
    surfaceContainerHigh = Color(0xFF232C27),
    surfaceContainerHighest = Color(0xFF2A342E),
    surfaceContainerLow = Color(0xFF161C19),
    surfaceContainerLowest = Color(0xFF0D1210)
)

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
    val isEnglish = lang == AppLang.EN

    val fonts = remember(lang) {
        if (isEnglish) {
            SabrFonts(body = DmSans, display = Fraunces)
        } else {
            SabrFonts(body = AnekBangla, display = NotoSerifBengali)
        }
    }
    val typography = remember(lang) {
        sabrTypography(fonts.body, fonts.display)
    }
    val colorScheme = remember(useDark) {
        if (useDark) sabrDarkScheme(palette) else sabrLightScheme(palette)
    }

    CompositionLocalProvider(
        LocalSabrPalette provides palette,
        LocalSabrFonts provides fonts
    ) {
        MaterialExpressiveTheme(
            colorScheme = colorScheme,
            motionScheme = MotionScheme.expressive(),
            shapes = SabrShapes,
            typography = typography,
            content = content
        )
    }
}
