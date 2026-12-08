package com.example.nextbite.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = VerdeClaro,
    onPrimary = Color(0xFF153223),
    primaryContainer = VerdeSuaveOscuro,
    onPrimaryContainer = TextoClaro,
    secondary = VerdeClaro,
    background = FondoOscuro,
    onBackground = TextoClaro,
    surface = TarjetaOscura,
    surfaceTint = VerdeClaro,
    surfaceDim = FondoOscuro,
    surfaceBright = TarjetaOscura,
    surfaceContainerLowest = FondoOscuro,
    surfaceContainerLow = TarjetaOscura,
    surfaceContainer = TarjetaOscura,
    surfaceContainerHigh = VerdeSuaveOscuro,
    surfaceContainerHighest = VerdeSuaveOscuro,
    onSurface = TextoClaro,
    surfaceVariant = VerdeSuaveOscuro,
    onSurfaceVariant = TextoSecundarioOscuro,
    secondaryContainer = VerdeSuaveOscuro,
    onSecondaryContainer = VerdeClaro,
    outline = TextoSecundarioOscuro,
    outlineVariant = BordeOscuro
)

private val LightColorScheme = lightColorScheme(
    primary = VerdeBosque,
    onPrimary = BlancoCalido,
    primaryContainer = VerdeSuave,
    onPrimaryContainer = TextoVerde,
    secondary = VerdeBosque,
    background = FondoCrema,
    onBackground = TextoVerde,
    surface = BlancoCalido,
    surfaceTint = VerdeBosque,
    surfaceDim = VerdeSuave,
    surfaceBright = BlancoCalido,
    surfaceContainerLowest = BlancoCalido,
    surfaceContainerLow = FondoCrema,
    surfaceContainer = BlancoCalido,
    surfaceContainerHigh = VerdeSuave,
    surfaceContainerHighest = VerdeSuave,
    onSurface = TextoVerde,
    surfaceVariant = VerdeSuave,
    onSurfaceVariant = TextoSecundario,
    secondaryContainer = VerdeSuave,
    onSecondaryContainer = VerdeBosque,
    outline = TextoSecundario,
    outlineVariant = BordeClaro
)

/**
 * Aplica la identidad visual de NextBite sin utilizar los colores dinámicos del teléfono.
 *
 * Ejemplo: `NextBiteTheme { Text("NextBite") }`.
 *
 * @param darkTheme Selecciona la paleta oscura; por defecto sigue el modo del sistema.
 * @param content Pantallas y componentes que utilizan esta paleta y tipografía.
 */
@Composable
fun NextBiteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Los colores pertenecen a NextBite y no dependen del fondo del teléfono.
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
