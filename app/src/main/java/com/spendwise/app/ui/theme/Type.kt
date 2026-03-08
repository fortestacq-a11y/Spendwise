package com.spendwise.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.spendwise.app.R

/**
 * Google Fonts provider — same fonts as the HTML designs:
 *   Plus Jakarta Sans (primary/display)
 *   Quicksand (organic/secondary)
 */
private val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage   = "com.google.android.gms",
    certificates      = R.array.com_google_android_gms_fonts_certs
)

val PlusJakartaSansFontFamily = FontFamily(
    Font(GoogleFont("Plus Jakarta Sans"), provider, FontWeight.Light),
    Font(GoogleFont("Plus Jakarta Sans"), provider, FontWeight.Normal),
    Font(GoogleFont("Plus Jakarta Sans"), provider, FontWeight.Medium),
    Font(GoogleFont("Plus Jakarta Sans"), provider, FontWeight.SemiBold),
    Font(GoogleFont("Plus Jakarta Sans"), provider, FontWeight.Bold),
    Font(GoogleFont("Plus Jakarta Sans"), provider, FontWeight.ExtraBold),
)

val QuicksandFontFamily = FontFamily(
    Font(GoogleFont("Quicksand"), provider, FontWeight.Light),
    Font(GoogleFont("Quicksand"), provider, FontWeight.Normal),
    Font(GoogleFont("Quicksand"), provider, FontWeight.Medium),
    Font(GoogleFont("Quicksand"), provider, FontWeight.SemiBold),
    Font(GoogleFont("Quicksand"), provider, FontWeight.Bold),
)

val SpendWiseTypography = Typography(
    // Large headings: "Welcome back", "Create account", etc.
    headlineLarge = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = 36.sp,
        color      = ZenDeep
    ),
    headlineMedium = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = 28.sp,
        color      = ZenDeep
    ),
    headlineSmall = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 22.sp,
        color      = ZenDeep
    ),
    // organic-font (Quicksand) — used for amounts, names
    titleLarge = TextStyle(
        fontFamily = QuicksandFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize   = 22.sp,
        color      = ZenDeep
    ),
    titleMedium = TextStyle(
        fontFamily = QuicksandFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 18.sp,
        color      = ZenText
    ),
    titleSmall = TextStyle(
        fontFamily = QuicksandFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize   = 14.sp,
        color      = ZenText
    ),
    bodyLarge = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize   = 16.sp,
        color      = ZenText
    ),
    bodyMedium = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize   = 14.sp,
        color      = ZenText
    ),
    bodySmall = TextStyle(
        fontFamily = QuicksandFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize   = 13.sp,
        color      = ZenText
    ),
    // Small ALL-CAPS labels with tracking: "TOTAL BALANCE", "EMAIL ADDRESS"
    labelSmall = TextStyle(
        fontFamily    = PlusJakartaSansFontFamily,
        fontWeight    = FontWeight.Bold,
        fontSize      = 10.sp,
        letterSpacing = 0.15.sp,
        color         = ZenText
    ),
)
