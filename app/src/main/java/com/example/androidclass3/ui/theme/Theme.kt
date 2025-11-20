package com.example.androidclass3.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    // Colores Primarios
    primary = Color(0xFF1E88E5), // Azul brillante para énfasis (botones)
    secondary = PurpleGrey80,
    tertiary = Pink80,

    // 🌑 Configuración del Fondo y Superficies en Modo Oscuro
    background = Color.Black, // Fondo principal
    surface = Color(0xFF121212), // Superficie (AppBars, Cards, Menús)

    // ⚪ Configuración del Texto en Modo Oscuro
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color.White, // Texto principal sobre fondo (listas)
    onSurface = Color.White // Texto sobre superficies (barras)
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
    /* Otros colores por defecto no modificados */
)

@Composable
fun AndroidClass3Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        // Forzamos DarkColorScheme si darkTheme es true o si lo configuramos en MainActivity
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // ¡Usamos la tipografía proporcionada!
        content = content
    )
}