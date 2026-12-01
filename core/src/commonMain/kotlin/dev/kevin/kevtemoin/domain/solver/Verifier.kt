package dev.kevin.kevtemoin.domain.solver

import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kevtemoin.domain.model.Scene
import dev.kevin.kevtemoin.domain.model.Sky
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.rules.Rules

/** Verdict du moteur sur une affaire. */
sealed interface Verdict {
    /** Un seul témoin est contredit, par un seul détail : l'affaire est juste. */
    data class Unique(
        val liar: Int,
        val key: Int,
    ) : Verdict

    data class Invalid(
        val reason: String,
    ) : Verdict
}

/**
 * Le juge des affaires : il prouve, à partir des seuls faits visibles, qu'exactement un témoin est
 * contredit, et par exactement un détail. Il vérifie aussi que la photo est jouable (cibles assez
 * grandes, qui ne se chevauchent pas) et qu'aucune phrase n'est contredite sans détail à toucher.
 */
object Verifier {
    const val MAX_WITNESSES = 3

    /** Plus petite cible tactile, en unités de scène (14 % de la largeur : 50 dp sur un téléphone). */
    const val MIN_TARGET = 14f

    fun verify(case: Case): Verdict {
        val problem = structure(case) ?: layout(case) ?: claims(case)
        if (problem != null) return Verdict.Invalid(problem)
        val pairs = Rules.contradictions(case)
        return when {
            pairs.isEmpty() -> Verdict.Invalid("Aucun témoin n'est contredit")
            // Chaque sujet n'est montré qu'une fois et chaque phrase a son sujet : une phrase n'est
            // démentie que par un détail au plus, donc deux paires veulent dire deux menteurs.
            pairs.size > 1 -> Verdict.Invalid("Plusieurs témoins sont contredits")
            else -> Verdict.Unique(liar = pairs[0].second, key = pairs[0].first)
        }
    }

    /** La réponse, si l'affaire est juste. */
    fun solve(case: Case): Verdict.Unique? = verify(case) as? Verdict.Unique

    private fun structure(case: Case): String? {
        val n = case.witnesses.size
        val persons = case.items.filterIsInstance<Person>()
        val reveals = case.items.flatMap { item -> item.reveals().map { it.topic to it.person } }
        return when {
            n !in 1..MAX_WITNESSES -> "De 1 à 3 témoins"
            case.witnesses
                .map { it.initial }
                .distinct()
                .size != n -> "Deux témoins ont la même initiale"
            case.items.count { it is Sky } != 1 -> "Il faut un ciel et un seul"
            (0 until n).any { w -> persons.count { it.witness == w } != 1 } -> "Chaque témoin doit être sur la photo"
            persons.any { it.witness != Facts.NOBODY && it.witness !in 0 until n } -> "Personne sans témoin"
            reveals.size != reveals.distinct().size -> "Deux éléments montrent la même chose"
            case.items.any { item -> item.reveals().any { !inRange(it) } } -> "Valeur hors limites sur la photo"
            else -> null
        }
    }

    private fun layout(case: Case): String? {
        val boxes = case.items.map { it.box }
        val outside = boxes.any { it.left < 0 || it.top < 0 || it.right > Scene.SIZE || it.bottom > Scene.SIZE }
        val small = boxes.any { it.w < MIN_TARGET || it.h < MIN_TARGET }
        val overlap = boxes.indices.any { i -> (i + 1 until boxes.size).any { j -> boxes[i].overlaps(boxes[j]) } }
        return when {
            outside -> "Élément hors de la photo"
            small -> "Cible trop petite"
            overlap -> "Deux cibles se chevauchent"
            else -> null
        }
    }

    private fun claims(case: Case): String? {
        val facts = case.witnesses.map { it.claim }
        val shown = case.items.flatMap { it.reveals() }
        return when {
            facts.any { !inRange(it) } -> "Phrase hors limites"
            facts.any { it.topic.personal != (it.person != Facts.NOBODY) } -> "Phrase sans personne"
            facts.any { it.topic.personal && it.person !in case.witnesses.indices } -> "Phrase sur un inconnu"
            facts.indices.any { i -> (0 until i).any { j -> facts[i].sameSubject(facts[j]) } } -> "Deux phrases sur le même sujet"
            facts.any { f -> shown.none { it.sameSubject(f) } && !unseenOk(f) } -> "Phrase démentie sans détail à toucher"
            else -> null
        }
    }

    /**
     * Une phrase sur un sujet absent de la photo n'est permise que si la photo ne peut pas la démentir :
     * l'heure sans horloge, ou l'absence d'une moto (d'une chèvre) qui n'est pas là.
     */
    private fun unseenOk(f: Fact): Boolean = f.topic == Topic.HEURE || (f.topic.presence && f.value == Facts.NO)

    private fun inRange(f: Fact): Boolean = f.value in f.topic.min until f.topic.values
}
