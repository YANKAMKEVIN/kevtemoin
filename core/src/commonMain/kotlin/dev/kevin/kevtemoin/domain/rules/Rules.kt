package dev.kevin.kevtemoin.domain.rules

import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.CaseState
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Item
import dev.kevin.kevtemoin.domain.model.MoveResult
import dev.kevin.kevtemoin.domain.model.Status

/**
 * Règles de l'enquête.
 *  - Un élément de la photo contredit une phrase s'il montre le même sujet avec une autre valeur.
 *  - Le joueur touche d'abord le détail qui contredit un témoin, puis désigne ce témoin.
 *  - Toucher un détail qui ne contredit personne est un essai à côté (expliqué, jamais puni).
 *  - Accuser un témoin que le détail ne contredit pas fait perdre l'enquête ; un toucher la reprend.
 */
object Rules {
    /** Codage des gestes sauvegardés : un élément touché vaut son numéro, une accusation [ACCUSE] + témoin. */
    const val ACCUSE = 100

    fun contradicts(
        item: Item,
        claim: Fact,
    ): Boolean = item.reveals().any { it.sameSubject(claim) && it.value != claim.value }

    fun confirms(
        item: Item,
        claim: Fact,
    ): Boolean = item.reveals().any { it == claim }

    /** Toutes les paires (élément, témoin) où l'élément contredit la phrase du témoin. */
    fun contradictions(case: Case): List<Pair<Int, Int>> =
        case.items.indices.flatMap { i ->
            case.witnesses.indices
                .filter { w -> contradicts(case.items[i], case.witnesses[w].claim) }
                .map { w -> i to w }
        }

    /** Début d'enquête ; pour une affaire « donnée », le détail est déjà entouré. */
    fun initial(case: Case): CaseState = CaseState(case, found = if (case.given) contradictions(case).firstOrNull()?.first else null)

    /** Le joueur touche l'élément [item] de la photo. */
    fun inspect(
        state: CaseState,
        item: Int,
    ): MoveResult {
        val case = state.case
        if (state.status != Status.PLAYING || item !in case.items.indices || item == state.found) return MoveResult.Ignored
        val element = case.items[item]
        val hit = case.witnesses.any { contradicts(element, it.claim) }
        if (!hit) {
            val confirms = case.witnesses.indexOfFirst { confirms(element, it.claim) }.takeIf { it >= 0 }
            return MoveResult.Missed(item, confirms, state.copy(misses = state.misses + 1))
        }
        val found = state.copy(found = item)
        // Un seul témoin : trouver le détail suffit à le démasquer (le premier niveau se gagne en un geste).
        return if (case.witnesses.size == 1) MoveResult.Solved(0, found.copy(status = Status.WON)) else MoveResult.Found(item, found)
    }

    /** Le joueur désigne le témoin [witness] comme menteur. */
    fun accuse(
        state: CaseState,
        witness: Int,
    ): MoveResult {
        val case = state.case
        if (state.status != Status.PLAYING || witness !in case.witnesses.indices) return MoveResult.Ignored
        val found = state.found ?: return MoveResult.NeedDetail
        return if (contradicts(case.items[found], case.witnesses[witness].claim)) {
            MoveResult.Solved(witness, state.copy(status = Status.WON))
        } else {
            MoveResult.Wrong(witness, state.copy(status = Status.LOST, accused = witness))
        }
    }

    /** Rejoue un geste codé (voir [ACCUSE]). */
    fun play(
        state: CaseState,
        move: Int,
    ): MoveResult = if (move >= ACCUSE) accuse(state, move - ACCUSE) else inspect(state, move)

    /** Nouvel état après un geste, s'il en produit un. */
    fun stateOf(result: MoveResult): CaseState? =
        when (result) {
            is MoveResult.Found -> result.state
            is MoveResult.Missed -> result.state
            is MoveResult.Solved -> result.state
            is MoveResult.Wrong -> result.state
            MoveResult.NeedDetail, MoveResult.Ignored -> null
        }
}
