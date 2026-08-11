package com.tuapellido.holaandroid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaClaro = lightColorScheme(

    primary = Azul40,
    onPrimary = Color.White,

    primaryContainer = Azul80,
    onPrimaryContainer = Color(0xFF001B3D),

    secondary = Verde40,
    onSecondary = Color.White,

    secondaryContainer = Verde80,
    onSecondaryContainer = Color(0xFF002118),

    background = Color(0xFFF8F9FF),
    surface = Color.White
)

@Composable
fun HolaAndroidTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = EsquemaClaro,
        content = content
    )
}