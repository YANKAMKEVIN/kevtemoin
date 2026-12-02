package dev.kevin.kevtemoin.ui.text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import dev.kevin.kevtemoin.domain.text.lexicon.Lexicon
import dev.kevin.kevtemoin.domain.text.lexicon.Lexicons
import dev.kevin.kit.ui.i18n.LocalAppLanguage

/** Les mots de la langue affichée : phrases des témoins, explications, prénoms et badges. */
@Composable
@ReadOnlyComposable
fun lexicon(): Lexicon = Lexicons.of(LocalAppLanguage.current)

private val MARKS = setOf(CharCategory.NON_SPACING_MARK, CharCategory.COMBINING_SPACING_MARK, CharCategory.ENCLOSING_MARK)

/** Lettres visibles d'un badge (une voyelle ou un virama attachés ne comptent pas à part). */
fun letters(badge: String): Int = badge.count { it.category !in MARKS }
