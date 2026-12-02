package dev.kevin.kevtemoin.domain.session

import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.CaseState
import dev.kevin.kevtemoin.domain.model.MoveResult
import dev.kevin.kevtemoin.domain.model.Status
import dev.kevin.kevtemoin.domain.rules.Rules
import dev.kevin.kevtemoin.domain.solver.Verdict
import dev.kevin.kevtemoin.domain.solver.Verifier
import dev.kevin.kevtemoin.domain.text.Explain
import dev.kevin.kevtemoin.domain.text.Line

/** Les marches de l'indice : la méthode, puis la loupe, puis (détail trouvé) le sujet à comparer. */
enum class HintStep { METHOD, ZONE, COMPARE }

/** Un indice qui explique le raisonnement ; [focus] est l'élément autour duquel la loupe se pose. */
data class Hint(
    val step: HintStep,
    val line: Line,
    val focus: Int? = null,
)

/** Enquête en cours, telle qu'on la sauvegarde : les gestes joués et l'aide utilisée. */
data class SavedRun(
    val moves: List<Int> = emptyList(),
    val retries: Int = 0,
    val hints: Int = 0,
)

/**
 * Une enquête : état courant, historique (pour reprendre après une fausse accusation), indices et
 * décompte de l'aide utilisée pour les étoiles.
 */
class GameSession(
    val case: Case,
    saved: SavedRun = SavedRun(),
) {
    /** La réponse, déduite des faits visibles par le moteur. */
    val solution: Verdict.Unique = checkNotNull(Verifier.solve(case)) { "Affaire injuste : ${Verifier.verify(case)}" }

    private val history = ArrayList<CaseState>()
    private val played = ArrayList<Int>()

    var state: CaseState = Rules.initial(case)
        private set

    var retries: Int = saved.retries
        private set

    var hints: Int = saved.hints
        private set

    val moves: List<Int> get() = played.toList()

    /** Après une fausse accusation, on reprend juste avant. */
    val canRetry: Boolean get() = state.status == Status.LOST && history.isNotEmpty()

    init {
        // Une sauvegarde abîmée s'arrête au premier geste sans effet : l'enquête reste jouable.
        for (move in saved.moves) {
            if (play(move) == null) break
        }
    }

    /** Joue un geste codé (voir [Rules.ACCUSE]) ; renvoie `null` s'il ne change rien. */
    private fun play(move: Int): MoveResult? {
        val result = Rules.play(state, move)
        val next = Rules.stateOf(result) ?: return null
        history += state
        played += move
        state = next
        return result
    }

    fun inspect(item: Int): MoveResult = play(item) ?: Rules.inspect(state, item)

    fun accuse(witness: Int): MoveResult = play(Rules.ACCUSE + witness) ?: Rules.accuse(state, witness)

    /** Reprend l'enquête juste avant la fausse accusation. */
    fun retry(): Boolean {
        if (!canRetry) return false
        state = history.removeAt(history.lastIndex)
        played.removeAt(played.lastIndex)
        retries++
        return true
    }

    fun restart() {
        history.clear()
        played.clear()
        state = Rules.initial(case)
        retries = 0
        hints = 0
    }

    fun snapshot(): SavedRun = SavedRun(moves, retries, hints)

    /** Demande un indice : il coûte une étoile, et chaque demande avance d'une marche. */
    fun hint(): Hint? {
        if (state.status != Status.PLAYING) return null
        val step =
            when {
                state.found != null -> HintStep.COMPARE
                hints == 0 -> HintStep.METHOD
                else -> HintStep.ZONE
            }
        hints++
        return hintFor(step)
    }

    private fun hintFor(step: HintStep): Hint =
        when (step) {
            HintStep.METHOD -> Hint(step, Explain.method(case))
            HintStep.ZONE -> Hint(step, Explain.zone(case, solution.key), solution.key)
            HintStep.COMPARE -> Hint(step, Explain.compare(case, checkNotNull(state.found)))
        }

    /** Étoiles d'une victoire : 3 sans aide ni erreur, 2 sans indice, 1 sinon. */
    fun stars(): Int =
        when {
            hints == 0 && retries == 0 && state.misses == 0 -> 3
            hints == 0 -> 2
            else -> 1
        }
}
