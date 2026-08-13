package com.tuapellido.directorioapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaColores = lightColorScheme(

    primary = AzulPrincipal,

    onPrimary = Color.White,

    primaryContainer = AzulClaro,

    secondary = VerdePrincipal,

    secondaryContainer = VerdeClaro,

    background = FondoClaro,

    surface = Color.White
)


@Composable
fun DirectorioAppTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = EsquemaColores,
        content = content
    )
}