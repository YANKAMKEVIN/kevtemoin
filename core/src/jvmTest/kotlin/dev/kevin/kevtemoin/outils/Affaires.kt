package dev.kevin.kevtemoin.outils

import dev.kevin.kevtemoin.domain.campaign.Campaign
import dev.kevin.kevtemoin.domain.generator.Difficulty
import dev.kevin.kevtemoin.domain.solver.Verifier
import dev.kevin.kevtemoin.domain.text.Explain
import dev.kevin.kevtemoin.domain.text.lexicon.Lexicons
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test

/**
 * Outil de relecture : imprime chaque affaire de la campagne (phrases, réponse, explication).
 * `KEV_AFFAIRES=1` (langue : `KEV_LANGUE=ENGLISH`…).
 */
class Affaires {
    @Test
    fun `imprime les affaires de la campagne`() {
        if (System.getenv("KEV_AFFAIRES") == null) return
        val fr = Lexicons.of(AppLanguage.valueOf(System.getenv("KEV_LANGUE") ?: "FRENCH"))
        for (n in 1..Campaign.LEVELS) {
            val case = Campaign.level(n)
            val s = checkNotNull(Verifier.solve(case))
            println("— Affaire $n (${case.quarter}, difficulté ${Difficulty.score(case)}, ${case.items.size} éléments)")
            case.witnesses.indices.forEach { println("   ${fr.name(Explain.who(case, it))} : « ${fr.render(Explain.claim(case, it))} »") }
            println("   indice : ${fr.render(Explain.method(case))}")
            println("   réponse : ${fr.render(Explain.solved(case, s.liar, s.key))}")
        }
    }
}
