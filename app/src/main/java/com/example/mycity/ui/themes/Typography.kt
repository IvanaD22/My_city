package com.example.mycity.ui.themes

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mycity.R
import androidx.compose.ui.text.font.FontStyle

// --- Definición de Familias de Fuentes Variables ---

// 1. Merriweather (Serifa para Títulos)
val MerriweatherFamily = FontFamily(
    Font(R.font.merriweather, FontWeight.Normal),
    Font(R.font.merriweather, FontWeight.Bold),
    Font(R.font.merriweather, FontWeight.SemiBold),
)

// 2. Inter (Sans-Serif para Cuerpo)
val InterFamily = FontFamily(
    Font(R.font.inter, FontWeight.Normal),
    Font(R.font.inter, FontWeight.Bold)
)

// --- Aplicación de Estilos con Contraste ---

val Typography = Typography(
    // TITULARES GRANDES (headlineLarge) - Usa MERRIWEATHER
    headlineLarge = TextStyle(
        fontFamily = MerriweatherFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp
    ),

    // TÍTULOS DE APP BAR y TARJETAS (titleLarge) - Usa MERRIWEATHER
    titleLarge = TextStyle(
        fontFamily = MerriweatherFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),

    // CUERPO PRINCIPAL (bodyLarge) - Usa INTER
    bodyLarge = TextStyle(
        fontFamily = InterFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),

    // SUBTÍTULOS DE TARJETAS (bodyMedium) - Usa INTER
    bodyMedium = TextStyle(
        fontFamily = InterFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp
    ),

    // ETIQUETAS PEQUEÑAS (labelSmall) - Usa INTER
    labelSmall = TextStyle(
        fontFamily = InterFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp

    ),
    headlineMedium = TextStyle(
        fontFamily = MerriweatherFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp, // Tamaño típico de headlineMedium
        lineHeight = 36.sp,
        letterSpacing = 0.sp
    )
)