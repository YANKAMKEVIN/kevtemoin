package dev.kevin.kevtemoin.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/** Thème du jeu : crème, encre brune, indigo pour agir ; Material 3 pour les composants système. */
@Composable
fun TemoinTheme(content: @Composable () -> Unit) {
    val scheme =
        lightColorScheme(
            primary = TemoinColors.Action,
            onPrimary = TemoinColors.White,
            secondary = TemoinColors.Gold,
            onSecondary = TemoinColors.Ink,
            background = TemoinColors.Cream,
            onBackground = TemoinColors.Ink,
            surface = TemoinColors.Paper,
            onSurface = TemoinColors.Ink,
            surfaceVariant = TemoinColors.CreamDeep,
            onSurfaceVariant = TemoinColors.InkSoft,
            outline = TemoinColors.Line,
            error = TemoinColors.Danger,
        )
    MaterialTheme(colorScheme = scheme) {
        CompositionLocalProvider(LocalTemoinTypography provides temoinTypography(), content = content)
    }
}

/** Accès court aux styles du jeu : `TemoinTheme.type.title`. */
object TemoinTheme {
    val type: TemoinTypography
        @Composable @ReadOnlyComposable
        get() = LocalTemoinTypography.current
}
