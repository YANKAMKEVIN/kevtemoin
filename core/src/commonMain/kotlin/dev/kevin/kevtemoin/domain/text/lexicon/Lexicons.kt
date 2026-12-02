package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kit.i18n.AppLanguage

/** Les mots de chaque langue du jeu. */
object Lexicons {
    fun of(language: AppLanguage): Lexicon =
        when (language) {
            AppLanguage.FRENCH -> French
            AppLanguage.ENGLISH -> English
            AppLanguage.MANDARIN -> Mandarin
            AppLanguage.HINDI -> Hindi
            AppLanguage.SPANISH -> Spanish
            AppLanguage.ARABIC -> Arabic
            AppLanguage.BENGALI -> Bengali
            AppLanguage.PORTUGUESE -> Portuguese
            AppLanguage.RUSSIAN -> Russian
            AppLanguage.URDU -> Urdu
            AppLanguage.INDONESIAN -> Indonesian
        }
}
