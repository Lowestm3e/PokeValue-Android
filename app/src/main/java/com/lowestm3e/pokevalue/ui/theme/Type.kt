
package com.lowestm3e.pokevalue.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.unit.sp
import com.lowestm3e.pokevalue.R

val googleSansFlex = FontFamily(
    Font(
        R.font.googlesansflex,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(
            FontVariation.Setting("ROND", 100f)
        )
    )
)

val Typography = Typography(

    headlineLarge = TextStyle(
        fontFamily = googleSansFlex,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp
    ),

    headlineMedium = TextStyle(
        fontFamily = googleSansFlex,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp
    ),

    titleLarge = TextStyle(
        fontFamily = googleSansFlex,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = googleSansFlex,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),

    bodyMedium = TextStyle(
        fontFamily = googleSansFlex,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),

    labelSmall = TextStyle(
        fontFamily = googleSansFlex,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp
    )
)
