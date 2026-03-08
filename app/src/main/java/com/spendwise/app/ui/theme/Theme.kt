package com.spendwise.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SpendWiseColorScheme = lightColorScheme(
    primary        = AccentGold,
    onPrimary      = StoneBase,
    background     = StoneBase,
    onBackground   = ZenText,
    surface        = StoneBase,
    onSurface      = ZenText,
    secondary      = ZenDeep,
    onSecondary    = StoneBase,
    error          = ZenRed,
)

@Composable
fun SpendWiseTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpendWiseColorScheme,
        typography  = SpendWiseTypography,
        shapes      = SpendWiseShapes,
        content     = content
    )
}
