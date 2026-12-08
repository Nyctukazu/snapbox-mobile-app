package com.example.snapboxmobileapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.snapboxmobileapp.R

val Inter = FontFamily(
    Font(R.font.inter_24pt_regular, FontWeight.Normal),
    Font(R.font.inter_24pt_medium, FontWeight.Medium),
    Font(R.font.inter_24pt_semi_bold, FontWeight.SemiBold),
    Font(R.font.inter_24pt_bold, FontWeight.Bold),
    Font(R.font.inter_24pt_light_italic, FontWeight.Light, FontStyle.Italic)
)

val Typography = Typography(
    // Header1: Inter Bold 24, spacing 50% (12.sp)
    headlineLarge = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        letterSpacing = 12.sp
    ),
    // Header2: Inter SemiBold 18, spacing 25% (4.5.sp)
    headlineMedium = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        letterSpacing = 4.5.sp
    ),
    // Header3: Inter SemiBold 14, spacing 10% (1.4.sp)
    titleMedium = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        letterSpacing = 1.4.sp
    ),
    // Paragraph: Inter Regular 12, spacing 0% (0.sp)
    bodyMedium = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        letterSpacing = 0.sp
    ),
    // Secondary: Inter Light Italic 8, spacing 0% (0.sp)
    bodySmall = TextStyle(
        fontFamily = Inter,
        fontWeight = FontWeight.Light,
        fontStyle = FontStyle.Italic,
        fontSize = 8.sp,
        letterSpacing = 0.sp
    )
)