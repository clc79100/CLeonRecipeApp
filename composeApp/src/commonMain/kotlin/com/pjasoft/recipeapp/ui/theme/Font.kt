package com.pjasoft.recipeapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import recipeapp512.composeapp.generated.resources.Res
import recipeapp512.composeapp.generated.resources.play_fair_display_bold
import recipeapp512.composeapp.generated.resources.play_fair_display_extra_bold
import recipeapp512.composeapp.generated.resources.play_fair_display_medium
import recipeapp512.composeapp.generated.resources.play_fair_display_regular
import recipeapp512.composeapp.generated.resources.play_fair_display_semi_bold

@Composable
fun playFairFontFamily() = FontFamily(
    Font(Res.font.play_fair_display_medium, weight = FontWeight.Medium),
    Font(Res.font.play_fair_display_regular, weight = FontWeight.Normal),
    Font(Res.font.play_fair_display_bold, weight = FontWeight.Bold),
    Font(Res.font.play_fair_display_semi_bold, weight = FontWeight.SemiBold),
    Font(Res.font.play_fair_display_extra_bold, weight = FontWeight.ExtraBold)
)

@Composable
fun playFairTypography() = Typography().run{
    val fontFamily = playFairFontFamily()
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