package dev.kevin.kevtemoin.domain.model

enum class Status { PLAYING, WON, LOST }

/**
 * État d'une enquête : le détail trouvé ([found], numéro d'élément), les touchers à côté ([misses]),
 * le témoin accusé à tort ([accused]) quand la partie est perdue.
 */
data class CaseState(
    val case: Case,
    val found: Int? = null,
    val misses: Int = 0,
    val accused: Int? = null,
    val status: Status = Status.PLAYING,
)

/** Résultat d'un geste du joueur. L'écran l'explique et l'anime tel quel. */
sealed interface MoveResult {
    /** Le détail touché contredit un témoin : il est entouré. */
    data class Found(
        val item: Int,
        val state: CaseState,
    ) : MoveResult

    /**
     * Le détail touché ne contredit personne. S'il confirme la phrase d'un témoin, [confirms] le nomme
     * (c'est ce qui apprend : « comme l'a dit Kofi »).
     */
    data class Missed(
        val item: Int,
        val confirms: Int?,
        val state: CaseState,
    ) : MoveResult

    /** Le menteur est démasqué. */
    data class Solved(
        val witness: Int,
        val state: CaseState,
    ) : MoveResult

    /** Ce témoin disait vrai : l'enquête est perdue (un toucher la reprend). */
    data class Wrong(
        val witness: Int,
        val state: CaseState,
    ) : MoveResult

    /** On n'accuse pas sans preuve : il faut d'abord trouver le détail. */
    data object NeedDetail : MoveResult

    /** Geste sans objet (enquête finie, numéro inconnu). */
    data object Ignored : MoveResult
}
