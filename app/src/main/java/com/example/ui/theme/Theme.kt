package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors =
  lightColorScheme(
    primary = MarigoldPrimary,
    onPrimary = Color.White,
    primaryContainer = MarigoldContainer,
    onPrimaryContainer = OnMarigoldContainer,
    secondary = LeafSecondary,
    onSecondary = Color.White,
    secondaryContainer = LeafContainer,
    onSecondaryContainer = OnLeafContainer,
    tertiary = SkyTertiary,
    onTertiary = Color.White,
    tertiaryContainer = SkyContainer,
    onTertiaryContainer = OnSkyContainer,
    background = PaperCream,
    onBackground = InkDark,
    surface = CardSurface,
    onSurface = InkDark,
    surfaceVariant = WarmSand,
    onSurfaceVariant = InkMuted,
    outline = SoftBorder,
    outlineVariant = WarmSandDeep,
    error = WrongCoral,
    onError = Color.White,
    errorContainer = WrongSurface,
    onErrorContainer = Color(0xFF7F1D1D),
  )

private val DarkColors =
  darkColorScheme(
    primary = AmberLight,
    onPrimary = Color(0xFF3E1800),
    primaryContainer = AmberContainerDark,
    onPrimaryContainer = MarigoldContainer,
    secondary = MintLight,
    onSecondary = Color(0xFF002E1C),
    secondaryContainer = MintContainerDark,
    onSecondaryContainer = LeafContainer,
    tertiary = SkyLight,
    onTertiary = Color(0xFF001E52),
    tertiaryContainer = SkyContainerDark,
    onTertiaryContainer = SkyContainer,
    background = ChalkboardBg,
    onBackground = ChalkText,
    surface = ChalkboardSurface,
    onSurface = ChalkText,
    surfaceVariant = ChalkboardSurfaceHigh,
    onSurfaceVariant = ChalkMuted,
    outline = Color(0xFF3A4458),
    outlineVariant = Color(0xFF2D3546),
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = WrongSurface,
  )

val AppShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
  )

@Composable
fun TiengViet1Theme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColors else LightColors

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    shapes = AppShapes,
    content = content,
  )
}
