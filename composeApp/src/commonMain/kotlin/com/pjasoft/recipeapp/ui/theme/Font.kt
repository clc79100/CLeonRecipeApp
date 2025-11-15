package com.pjasoft.recipeapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import recipeapp512.composeapp.generated.resources.Res
import recipeapp512.composeapp.generated.resources.ibm_plex_sans_condensed_bold
import recipeapp512.composeapp.generated.resources.ibm_plex_sans_condensed_light
import recipeapp512.composeapp.generated.resources.ibm_plex_sans_condensed_medium
import recipeapp512.composeapp.generated.resources.ibm_plex_sans_condensed_regular

@Composable
fun ibmPlexSansFontFamily() = FontFamily(
   Font(Res.font.ibm_plex_sans_condensed_light, weight = FontWeight.Light),
    Font(Res.font.ibm_plex_sans_condensed_medium, weight = FontWeight.Medium),
    Font(Res.font.ibm_plex_sans_condensed_regular, weight = FontWeight.Normal),
    Font(Res.font.ibm_plex_sans_condensed_bold, weight = FontWeight.Bold),
)

@Composable
fun imbPlexSansTypography() = Typography().run{
    val fontFamily = ibmPlexSansFontFamily()
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily = fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
}