package com.smartstore.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.smartstore.app.R
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.smartstore.app.data.ActivityRegistry
import androidx.compose.ui.unit.sp

/* ─── Brand Core – Fintech Executive Palette ─────────────────────────────── */
val DeepTeal        = Color(0xFF0F766E)
val BrightTeal      = Color(0xFF2DD4BF)
val ChampagneGold   = Color(0xFFC9A227)
val ObsidianBg      = Color(0xFF0B0F14)
val GraphiteSurface = Color(0xFF141A22)
val WarmOffWhite    = Color(0xFFF7F6F3)
val NavyHeroStart   = Color(0xFF0B0F14)
val NavyHeroEnd     = Color(0xFF0F766E)
val NavyHeroMid     = Color(0xFF0B3A3B)
val CyanAccent      = BrightTeal
val IndigoAccent    = Color(0xFF6366F1)
val BluePrimary     = DeepTeal
val EmeraldProfit   = Color(0xFF10B981)
val AmberWarn       = Color(0xFFF59E0B)
val RoseAlert       = Color(0xFFEF4444)

/* ─── Semantic tokens (success / warn / danger / archive / borders / glass) ─ */
@Immutable
data class SmartStoreSemanticColors(
    val archiveBg: Color,
    val archiveIcon: Color,
    val archiveFg: Color,
    val successFg: Color,
    val successBg: Color,
    val warnFg: Color,
    val warnBg: Color,
    val dangerFg: Color,
    val dangerBg: Color,
    val cardBorder: Color,
    val cardBorderStrong: Color,
    val subtleSurface: Color,
    val elevatedSurface: Color,
    val heroOverlay: Color,
    val dividerSoft: Color,
    val glassBg: Color,
    val glassBorder: Color,
    val shimmerHint: Color
)

private val LightSemanticColors = SmartStoreSemanticColors(
    archiveBg        = Color(0xFFFFF8EB),
    archiveIcon      = Color(0xFFB45309),
    archiveFg        = Color(0xFF78350F),
    successFg        = Color(0xFF065F46),
    successBg        = Color(0xFF10B981).copy(alpha = 0.11f),
    warnFg           = Color(0xFF92400E),
    warnBg           = Color(0xFFF59E0B).copy(alpha = 0.12f),
    dangerFg         = Color(0xFFB91C1C),
    dangerBg         = Color(0xFFEF4444).copy(alpha = 0.10f),
    cardBorder       = Color(0xFFE4E2DC),
    cardBorderStrong = Color(0xFFD3CFC6),
    subtleSurface    = Color(0xFFEFECE6),
    elevatedSurface  = Color(0xFFFFFFFF),
    heroOverlay      = Color(0xFF0A1426),
    dividerSoft      = Color(0xFFEAE7E1),
    glassBg          = Color.White.copy(alpha = 0.08f),
    glassBorder      = Color.White.copy(alpha = 0.14f),
    shimmerHint      = Color(0xFF94A3B8).copy(alpha = 0.16f)
)

private val DarkSemanticColors = SmartStoreSemanticColors(
    archiveBg        = Color(0xFF281F0B),
    archiveIcon      = Color(0xFFFBBF24),
    archiveFg        = Color(0xFFFDE68A),
    successFg        = Color(0xFF34D399),
    successBg        = Color(0xFF10B981).copy(alpha = 0.15f),
    warnFg           = Color(0xFFFBBF24),
    warnBg           = Color(0xFFF59E0B).copy(alpha = 0.15f),
    dangerFg         = Color(0xFFFCA5A5),
    dangerBg         = Color(0xFFEF4444).copy(alpha = 0.15f),
    cardBorder       = Color(0xFF24303E),
    cardBorderStrong = Color(0xFF334155),
    subtleSurface    = Color(0xFF10151C),
    elevatedSurface  = Color(0xFF141A22),
    heroOverlay      = Color(0xFF050A14),
    dividerSoft      = Color(0xFF1E2733),
    glassBg          = Color.White.copy(alpha = 0.07f),
    glassBorder      = Color.White.copy(alpha = 0.12f),
    shimmerHint      = Color.White.copy(alpha = 0.06f)
)

val LocalSmartStoreColors = staticCompositionLocalOf { LightSemanticColors }

/* ─── Reusable Premium Brushes ───────────────────────────────────────────── */
val BrandHeroBrush: Brush
    get() = Brush.linearGradient(
        listOf(
            Color(0xFF0F766E),
            Color(0xFF0B3A3B),
            Color(0xFF0B0F14)
        )
    )

val BrandButtonBrush: Brush
    get() = Brush.horizontalGradient(
        listOf(
            Color(0xFF0B5E58),
            Color(0xFF0F766E)
        )
    )

val BrandEmblemBrush: Brush
    get() = Brush.linearGradient(
        listOf(
            Color(0xFF0A1F3A),
            Color(0xFF0E3A5C),
            Color(0xFF0891B2)
        )
    )

/* ─── Light scheme ───────────────────────────────────────────────────────── */
private val LightColors = lightColorScheme(
    primary                 = BluePrimary,
    onPrimary               = Color.White,
    primaryContainer        = Color(0xFFDBEAFE),
    onPrimaryContainer      = Color(0xFF1E3A8A),
    secondary               = Color(0xFF0891B2),
    onSecondary             = Color.White,
    secondaryContainer      = Color(0xFFCFFAFE),
    onSecondaryContainer    = Color(0xFF164E63),
    tertiary                = EmeraldProfit,
    onTertiary              = Color.White,
    tertiaryContainer       = Color(0xFFD1FAE5),
    onTertiaryContainer     = Color(0xFF065F46),
    background              = WarmOffWhite,
    onBackground            = Color(0xFF0A1220),
    surface                 = Color(0xFFFFFFFF),
    onSurface               = Color(0xFF0A1220),
    surfaceVariant          = Color(0xFFECEAE4),
    onSurfaceVariant        = Color(0xFF475569),
    surfaceContainerLowest  = Color(0xFFFFFFFF),
    surfaceContainerLow     = Color(0xFFFAFBFE),
    surfaceContainer        = Color(0xFFF2F6FC),
    surfaceContainerHigh    = Color(0xFFE8EEF7),
    surfaceContainerHighest = Color(0xFFDFE7F3),
    outline                 = Color(0xFFCBD5E1),
    outlineVariant          = Color(0xFFE4E2DC),
    error                   = RoseAlert,
    onError                 = Color.White,
    errorContainer          = Color(0xFFFEE2E2),
    onErrorContainer        = Color(0xFF991B1B),
    inverseSurface          = Color(0xFF1E293B),
    inverseOnSurface        = Color(0xFFF1F5F9),
    inversePrimary          = Color(0xFF93C5FD),
    scrim                   = Color(0xFF0A1220)
)

/* ─── Dark scheme ────────────────────────────────────────────────────────── */
private val DarkColors = darkColorScheme(
    primary                 = Color(0xFF60A5FA),
    onPrimary               = Color(0xFF071324),
    primaryContainer        = Color(0xFF173161),
    onPrimaryContainer      = Color(0xFFDBEAFE),
    secondary               = CyanAccent,
    onSecondary             = Color(0xFF05293D),
    secondaryContainer      = Color(0xFF0C3647),
    onSecondaryContainer    = Color(0xFFCFFAFE),
    tertiary                = Color(0xFF34D399),
    onTertiary              = Color(0xFF04382A),
    tertiaryContainer       = Color(0xFF054736),
    onTertiaryContainer     = Color(0xFFA7F3D0),
    background              = ObsidianBg,
    onBackground            = Color(0xFFF1F5F9),
    surface                 = GraphiteSurface,
    onSurface               = Color(0xFFF1F5F9),
    surfaceVariant          = Color(0xFF1C2530),
    onSurfaceVariant        = Color(0xFF94A3B8),
    surfaceContainerLowest  = ObsidianBg,
    surfaceContainerLow     = Color(0xFF10151C),
    surfaceContainer        = GraphiteSurface,
    surfaceContainerHigh    = Color(0xFF17243C),
    surfaceContainerHighest = Color(0xFF1D2C48),
    outline                 = Color(0xFF283957),
    outlineVariant          = Color(0xFF24303E),
    error                   = Color(0xFFF87171),
    onError                 = Color(0xFF450A0A),
    errorContainer          = Color(0xFF7F1D1D),
    onErrorContainer        = Color(0xFFFECACA),
    inverseSurface          = Color(0xFFE2E8F0),
    inverseOnSurface        = Color(0xFF1E293B),
    inversePrimary          = Color(0xFF1E40AF),
    scrim                   = Color(0xFF000000)
)

/* ─── Shapes – softer executive radii ────────────────────────────────────── */
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(9.dp),
    small      = RoundedCornerShape(12.dp),
    medium     = RoundedCornerShape(16.dp),
    large      = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

/* ─── Typography – Noto Kufi Arabic, tuned for clarity & financial figures ─ */
val AppFontFamily = FontFamily(
    Font(R.font.noto_kufi_arabic_regular, FontWeight.Normal),
    Font(R.font.noto_kufi_arabic_regular, FontWeight.Medium),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.SemiBold),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.Bold),
    Font(R.font.noto_kufi_arabic_bold, FontWeight.ExtraBold)
)

private val AppTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        fontWeight = FontWeight.ExtraBold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 27.sp,
        lineHeight = 35.sp,
        fontWeight = FontWeight.ExtraBold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.3).sp
    ),
    headlineSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 22.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.ExtraBold,
        fontFeatureSettings = "tnum",
        letterSpacing = (-0.2).sp
    ),
    titleLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum"
    ),
    titleMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Bold,
        fontFeatureSettings = "tnum"
    ),
    titleSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    bodyLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 14.5.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal,
        fontFeatureSettings = "tnum"
    ),
    bodyMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal,
        fontFeatureSettings = "tnum"
    ),
    bodySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 12.sp,
        lineHeight = 17.sp,
        fontWeight = FontWeight.Normal,
        fontFeatureSettings = "tnum"
    ),
    labelLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.SemiBold,
        fontFeatureSettings = "tnum"
    ),
    labelMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
        fontFeatureSettings = "tnum"
    ),
    labelSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontSize = 10.5.sp,
        lineHeight = 14.sp,
        fontWeight = FontWeight.Medium,
        fontFeatureSettings = "tnum"
    )
)

private val LatinTypography = AppTypography.copy(
    displayLarge = AppTypography.displayLarge.copy(fontFamily = FontFamily.Default),
    displayMedium = AppTypography.displayMedium.copy(fontFamily = FontFamily.Default),
    displaySmall = AppTypography.displaySmall.copy(fontFamily = FontFamily.Default),
    headlineLarge = AppTypography.headlineLarge.copy(fontFamily = FontFamily.Default),
    headlineMedium = AppTypography.headlineMedium.copy(fontFamily = FontFamily.Default),
    headlineSmall = AppTypography.headlineSmall.copy(fontFamily = FontFamily.Default),
    titleLarge = AppTypography.titleLarge.copy(fontFamily = FontFamily.Default),
    titleMedium = AppTypography.titleMedium.copy(fontFamily = FontFamily.Default),
    titleSmall = AppTypography.titleSmall.copy(fontFamily = FontFamily.Default),
    bodyLarge = AppTypography.bodyLarge.copy(fontFamily = FontFamily.Default),
    bodyMedium = AppTypography.bodyMedium.copy(fontFamily = FontFamily.Default),
    bodySmall = AppTypography.bodySmall.copy(fontFamily = FontFamily.Default),
    labelLarge = AppTypography.labelLarge.copy(fontFamily = FontFamily.Default),
    labelMedium = AppTypography.labelMedium.copy(fontFamily = FontFamily.Default),
    labelSmall = AppTypography.labelSmall.copy(fontFamily = FontFamily.Default)
)

@Composable
fun SmartStoreTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    val activityType = try { ActivityRegistry.activeType(ctx) } catch (_: Exception) { "general" }
    val identity = ActivityVisualCatalog.forType(activityType)
    val semantic = if (darkTheme) DarkSemanticColors else LightSemanticColors
    // Noto Kufi is optimized for Arabic; Latin languages use the platform's native sans family.
    val typography = if (Tr.lang == "ar") AppTypography else LatinTypography
    val scheme = if (darkTheme) {
        DarkColors.copy(
            primary = identity.primaryDark,
            secondary = identity.accent,
            primaryContainer = identity.accentSoftDark,
            onPrimaryContainer = identity.primaryDark
        )
    } else {
        LightColors.copy(
            primary = identity.primaryLight,
            secondary = identity.accent,
            primaryContainer = identity.accentSoftLight,
            onPrimaryContainer = identity.primaryLight
        )
    }
    CompositionLocalProvider(
        LocalSmartStoreColors provides semantic,
        LocalActivityIdentity provides identity
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography = typography,
            shapes = AppShapes,
            content = content
        )
    }
}
