package com.example.memorama.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme
import androidx.tv.material3.lightColorScheme

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MemoramaTheme(
    isInDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (isInDarkTheme) {
        darkColorScheme(
            primary = CardBlueDark,
            secondary = CardGreenDark,
            tertiary = CardOrangeDark,
            background = CardBackgroundDark,
            surface = CardBackgroundDark,
        )
    } else {
        lightColorScheme(
            primary = CardBlue,
            secondary = CardGreen,
            tertiary = CardOrange,
            background = CardBackground,
            surface = CardBackground,
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
