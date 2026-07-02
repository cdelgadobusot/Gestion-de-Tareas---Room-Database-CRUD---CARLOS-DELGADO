package com.utp.fisc.gestiontareasroomcrud.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = AzulPrincipal,
    secondary = VerdeSecundario,
    secondaryContainer = VerdeSuave,
    background = FondoClaro,
    surface = SuperficieClara,
    error = RojoError
)

@Composable
fun GestionTareasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
