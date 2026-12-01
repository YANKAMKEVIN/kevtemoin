package dev.kevin.kevtemoin.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import dev.kevin.kevtemoin.scene.ColorMath
import dev.kevin.kevtemoin.scene.Palette
import dev.kevin.kevtemoin.ui.theme.TemoinColors
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * L'interface peint avec la palette vérifiée par les tests du moteur (contraste WCAG, daltonismes) :
 * on contrôle ici qu'elle n'en a pas dévié, et les contrastes propres à l'écran.
 */
class PaletteTest {
    private fun argb(c: Color): Long = c.toArgb().toLong() and 0xFFFFFFFFL

    @Test
    fun `les couleurs de l'interface sont celles de la palette verifiee`() {
        assertEquals(Palette.CREAM, argb(TemoinColors.Cream))
        assertEquals(Palette.INK, argb(TemoinColors.Ink))
        assertEquals(Palette.ACTION, argb(TemoinColors.Action))
        assertEquals(Palette.GOLD, argb(TemoinColors.Gold))
        assertEquals(Palette.DANGER, argb(TemoinColors.Danger))
        Palette.BADGES.indices.forEach { w ->
            assertEquals(Palette.BADGES[w], argb(TemoinColors.badge(w)))
            assertEquals(Palette.BADGE_GLYPHS[w], argb(TemoinColors.badgeGlyph(w)))
        }
        assertEquals(argb(TemoinColors.badge(0)), argb(TemoinColors.badge(Palette.BADGES.size)))
    }

    @Test
    fun `textes de l'ecran - encre sur papier - blanc sur l'action - tampon rouge sur papier`() {
        val pairs =
            listOf(
                "encre sur jaune" to (TemoinColors.Ink to TemoinColors.Gold),
                "blanc sur le contour du bouton" to (TemoinColors.White to TemoinColors.ActionDeep),
                "tampon MENTEUR" to (TemoinColors.Danger to TemoinColors.Paper),
                "encre sur crème foncée" to (TemoinColors.Ink to TemoinColors.CreamDeep),
            )
        pairs.forEach { (name, colors) ->
            val ratio = ColorMath.contrast(argb(colors.first), argb(colors.second))
            assertTrue(ratio >= TEXT_CONTRAST, "$name : $ratio")
        }
    }

    private companion object {
        const val TEXT_CONTRAST = 4.5
    }
}
