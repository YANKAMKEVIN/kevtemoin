package dev.kevin.kevtemoin.domain.generator

import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.TopicKind
import dev.kevin.kevtemoin.domain.rules.Rules
import dev.kevin.kevtemoin.domain.solver.Verifier
import kotlin.math.abs

/**
 * Mesure de difficulté d'une affaire : plus il y a d'éléments à examiner, de vérités vérifiables
 * (fausses pistes), et plus le mensonge est discret (petit objet, quantité à un cran, phrase sur un
 * autre témoin), plus l'affaire est dure.
 */
object Difficulty {
    fun score(case: Case): Int {
        val solution = Verifier.solve(case) ?: return -1
        val lie = case.witnesses[solution.liar].claim
        val shown = case.items[solution.key].reveals().first { it.sameSubject(lie) }
        val confirmations =
            case.items.sumOf { item -> case.witnesses.count { Rules.confirms(item, it.claim) } }
        val passersby = case.items.count { it is Person && it.witness == Facts.NOBODY }
        return case.items.size + CONFIRM_WEIGHT * confirmations + KIND_WEIGHT * weight(lie, solution.liar) +
            subtlety(lie, shown) + passersby
    }

    /** Discrétion du sujet du mensonge : le ciel saute aux yeux, une phrase sur un autre beaucoup moins. */
    fun weight(
        lie: Fact,
        liar: Int,
    ): Int =
        when {
            lie.topic == Topic.MOMENT || lie.topic == Topic.METEO -> 0
            lie.topic.kind == TopicKind.SCENE -> 1
            lie.topic.kind == TopicKind.COUNT -> 2
            lie.person == liar -> 2
            else -> 3
        }

    private fun subtlety(
        lie: Fact,
        shown: Fact,
    ): Int {
        val gap = abs(lie.value - shown.value)
        return when {
            lie.topic == Topic.HEURE && (gap <= 2 || gap >= HOURS - 2) -> SUBTLE
            lie.topic.kind == TopicKind.COUNT && gap == 1 -> SUBTLE
            else -> 0
        }
    }

    private const val CONFIRM_WEIGHT = 2
    private const val KIND_WEIGHT = 2
    private const val SUBTLE = 2
    private const val HOURS = 12
}
