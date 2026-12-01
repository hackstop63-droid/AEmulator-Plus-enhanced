package app.aemu.ui

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Astrawork-style Void palette: near-black surfaces, quiet borders and high-contrast neutral controls.
private val Light = lightColorScheme(
    primary = Color(0xFF26282C), onPrimary = Color.White,
    primaryContainer = Color(0xFFE3E4E7), onPrimaryContainer = Color(0xFF191A1D),
    secondary = Color(0xFF5A5D63), onSecondary = Color.White,
    secondaryContainer = Color(0xFFE4E5E8), onSecondaryContainer = Color(0xFF202124),
    tertiary = Color(0xFF58616C), onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE3E6EA), onTertiaryContainer = Color(0xFF1E2227),
    background = Color(0xFFF5F5F6), surface = Color(0xFFF7F7F8),
    surfaceVariant = Color(0xFFE9EAEC), onSurfaceVariant = Color(0xFF5E6066),
    surfaceContainerLowest = Color.White, surfaceContainerLow = Color(0xFFF1F1F3),
    surfaceContainer = Color(0xFFECEDEF), surfaceContainerHigh = Color(0xFFE3E4E7),
    surfaceContainerHighest = Color(0xFFDADCE0), outline = Color(0xFF777A80),
    outlineVariant = Color(0xFFC5C7CB),
    error = Color(0xFFBA1A1A),
)

private val Dark = darkColorScheme(
    primary = Color(0xFFF2F2F2), onPrimary = Color(0xFF080808),
    primaryContainer = Color(0xFF1C1C1C), onPrimaryContainer = Color(0xFFF2F2F2),
    secondary = Color(0xFFD5D7DB), onSecondary = Color(0xFF080808),
    secondaryContainer = Color(0xFF242424), onSecondaryContainer = Color(0xFFE8E8E8),
    tertiary = Color(0xFFB8BEC7), onTertiary = Color(0xFF080808),
    tertiaryContainer = Color(0xFF282B30), onTertiaryContainer = Color(0xFFE1E3E6),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF000000), onBackground = Color(0xFFF2F2F2),
    surface = Color(0xFF080808), onSurface = Color(0xFFF2F2F2),
    surfaceVariant = Color(0xFF111111), onSurfaceVariant = Color(0xFFB8B8B8),
    outline = Color(0xFF3A3A3A), outlineVariant = Color(0xFF1C1C1C),
    scrim = Color(0xFF000000), inverseSurface = Color(0xFFE8E8E8),
    inverseOnSurface = Color(0xFF202020), inversePrimary = Color(0xFF55585D),
    surfaceDim = Color(0xFF000000), surfaceBright = Color(0xFF202020),
    surfaceContainerLowest = Color(0xFF000000), surfaceContainerLow = Color(0xFF050505),
    surfaceContainer = Color(0xFF090909), surfaceContainerHigh = Color(0xFF101010),
    surfaceContainerHighest = Color(0xFF161616),
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

private val base = Typography()
private val AppType = base.copy(
    displaySmall = base.displaySmall.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.8).sp),
    headlineLarge = base.headlineLarge.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.5).sp),
    headlineMedium = base.headlineMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.25).sp),
    titleLarge = base.titleLarge.copy(fontWeight = FontWeight.SemiBold),
    labelLarge = base.labelLarge.copy(fontWeight = FontWeight.SemiBold),
)

private fun hsl(h: Float, s: Float, l: Float) =
    Color(androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(((h % 360f) + 360f) % 360f, s.coerceIn(0f, 1f), l.coerceIn(0f, 1f))))

private fun onColor(c: Color) = if (c.luminance() > 0.5f) Color(0xFF1B1B1B) else Color.White

/** Builds a full Material 3 scheme from a single seed color picked by the user. */
fun schemeFromSeed(seed: Color, dark: Boolean): androidx.compose.material3.ColorScheme {
    val hsl = FloatArray(3)
    androidx.core.graphics.ColorUtils.colorToHSL(seed.toArgb(), hsl)
    val h = hsl[0]
    val s = hsl[1].coerceIn(0.25f, 1f)
    val ns = (s * 0.3f).coerceAtMost(0.16f) // neutral tint for surfaces
    return if (!dark) {
        val primary = seed
        lightColorScheme(
            primary = primary, onPrimary = onColor(primary),
            primaryContainer = hsl(h, s, 0.90f), onPrimaryContainer = hsl(h, s, 0.12f),
            secondary = hsl(h, s * 0.28f, 0.38f), onSecondary = Color.White,
            secondaryContainer = hsl(h, s * 0.45f, 0.90f), onSecondaryContainer = hsl(h, s * 0.4f, 0.12f),
            tertiary = hsl(h + 60f, s * 0.3f, 0.38f), onTertiary = Color.White,
            tertiaryContainer = hsl(h + 60f, s * 0.5f, 0.88f), onTertiaryContainer = hsl(h + 60f, s * 0.4f, 0.12f),
            background = hsl(h, ns, 0.98f), surface = hsl(h, ns, 0.98f),
            surfaceContainerLow = hsl(h, ns, 0.96f), surfaceContainer = hsl(h, ns, 0.94f),
            surfaceContainerHigh = hsl(h, ns, 0.92f), surfaceContainerHighest = hsl(h, ns, 0.90f),
            error = Color(0xFFBA1A1A),
        )
    } else {
        val primary = hsl(h, s, 0.78f)
        darkColorScheme(
            primary = primary, onPrimary = hsl(h, s, 0.16f),
            primaryContainer = hsl(h, s, 0.26f), onPrimaryContainer = hsl(h, s, 0.90f),
            secondary = hsl(h, s * 0.4f, 0.80f), onSecondary = hsl(h, s * 0.3f, 0.16f),
            secondaryContainer = hsl(h, s * 0.3f, 0.26f), onSecondaryContainer = hsl(h, s * 0.45f, 0.90f),
            tertiary = hsl(h + 60f, s * 0.4f, 0.78f), onTertiary = hsl(h + 60f, s * 0.3f, 0.16f),
            tertiaryContainer = hsl(h + 60f, s * 0.3f, 0.26f), onTertiaryContainer = hsl(h + 60f, s * 0.5f, 0.88f),
            background = hsl(h, ns, 0.08f), surface = hsl(h, ns, 0.08f),
            surfaceContainerLow = hsl(h, ns, 0.10f), surfaceContainer = hsl(h, ns, 0.13f),
            surfaceContainerHigh = hsl(h, ns, 0.17f), surfaceContainerHighest = hsl(h, ns, 0.21f),
        )
    }
}

@Composable
fun AemuTheme(forceDark: Boolean? = null, content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    // the main screen stays alive while the settings screen changes the theme: follow the stored value
    val rev = androidx.compose.runtime.remember { androidx.compose.runtime.mutableIntStateOf(0) }
    androidx.compose.runtime.DisposableEffect(ctx) {
        val sp = app.aemu.AppPrefs.prefs(ctx)
        val l = android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, _ -> rev.intValue++ }
        sp.registerOnSharedPreferenceChangeListener(l)
        onDispose { sp.unregisterOnSharedPreferenceChangeListener(l) }
    }
    rev.intValue
    val dark = forceDark ?: when (app.aemu.AppPrefs.theme(ctx)) {
        app.aemu.AppPrefs.THEME_LIGHT -> false
        app.aemu.AppPrefs.THEME_DARK -> true
        else -> isSystemInDarkTheme()
    }
    val accent = app.aemu.AppPrefs.accentColor(ctx)
    val scheme = when {
        accent != 0 -> schemeFromSeed(Color(accent), dark)
        Build.VERSION.SDK_INT >= 31 && app.aemu.AppPrefs.dynamicColor(ctx) -> if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        dark -> Dark
        else -> Light
    }
    MaterialExpressiveTheme(
        colorScheme = scheme,
        motionScheme = MotionScheme.expressive(),
        shapes = AppShapes,
        typography = AppType,
        content = {
            Box(Modifier.fillMaxSize()) {
                AemuBackdrop(Modifier.fillMaxSize())
                content()
            }
        },
    )
}

/** Quiet, layered background inspired by the Void glass surfaces used in Astra Work. */
@Composable
private fun AemuBackdrop(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Canvas(modifier) {
        drawRect(Brush.linearGradient(listOf(colors.background, colors.surfaceContainerLow, colors.background)))
        val radius = size.maxDimension * 0.72f
        val top = Offset(size.width * 0.1f, size.height * 0.04f)
        drawCircle(
            Brush.radialGradient(listOf(colors.surfaceBright.copy(alpha = 0.20f), Color.Transparent), top, radius),
            radius = radius,
            center = top,
        )
        val lower = Offset(size.width * 0.98f, size.height * 0.9f)
        drawCircle(
            Brush.radialGradient(listOf(colors.surfaceContainerHighest.copy(alpha = 0.18f), Color.Transparent), lower, radius),
            radius = radius,
            center = lower,
        )
    }
}

val Mono = TextStyle(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace, fontSize = 11.sp, lineHeight = 14.sp)
