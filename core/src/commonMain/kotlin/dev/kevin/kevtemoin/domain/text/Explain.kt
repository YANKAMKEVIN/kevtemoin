package dev.kevin.kevtemoin.domain.text

import dev.kevin.kevtemoin.domain.model.Balloons
import dev.kevin.kevtemoin.domain.model.Cage
import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.FishBasin
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kevtemoin.domain.model.Sky
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.rules.Rules

/**
 * Tout ce que l'inspectrice explique : ce que montre un détail, pourquoi un toucher tombe à côté,
 * pourquoi un témoin disait vrai, et les indices qui guident le raisonnement sans jouer à ta place.
 */
object Explain {
    const val NEED_DETAIL = "D’abord une preuve : touche sur la photo le détail qui cloche."

    /** Ce que montre l'élément [item] à propos du fait [fact]. */
    fun shows(
        case: Case,
        item: Int,
        fact: Fact,
    ): String {
        val element = case.items[item]
        return when {
            element is Sky -> sky(element)
            fact.topic == Topic.HEURE -> "L’horloge marque ${Phrases.hour(fact.value)}."
            element is Cage -> "La cage contient ${Phrases.count(element.count, "poulet")}."
            element is FishBasin -> "La bassine contient ${Phrases.count(element.count, "poisson")}."
            element is Balloons -> "On compte ${Phrases.count(element.count, "ballon")} au mur."
            fact.topic.personal -> person(case, fact)
            else -> Texts.SHOWN_SCENE.getValue(fact.topic)[fact.value]
        }
    }

    /** Description d'un élément dont aucune phrase ne parle. */
    fun describe(
        case: Case,
        item: Int,
    ): String {
        val element = case.items[item]
        return when {
            element is Person && element.witness == Facts.NOBODY -> "Un passant du quartier : il ne témoigne pas."
            element is Person -> fill("Rien chez %n ne dément une phrase.", case, element.witness)
            else -> "${shows(case, item, element.reveals().first())} Aucun témoin n’en parle."
        }
    }

    /** Le détail [item] contredit une phrase. */
    fun found(
        case: Case,
        item: Int,
    ): String = "${shows(case, item, contradicted(case, item))} Ça ne colle pas avec une des phrases : qui ment ?"

    /** Le détail [item] ne contredit personne ; s'il donne raison à [confirms], on le dit. */
    fun missed(
        case: Case,
        item: Int,
        confirms: Int?,
    ): String {
        if (confirms == null) return describe(case, item)
        val claim = case.witnesses[confirms].claim
        return "${shows(case, item, claim)} Comme l’a dit ${case.witnesses[confirms].name} : rien ne cloche ici."
    }

    /** Le témoin [witness], accusé à tort à partir du détail [found], disait vrai. */
    fun wrong(
        case: Case,
        found: Int,
        witness: Int,
    ): String {
        val w = case.witnesses[witness]
        return if (Rules.confirms(case.items[found], w.claim)) {
            "${w.name} disait vrai : ce détail lui donne raison. Relis les autres phrases."
        } else {
            "${w.name} disait vrai : ce détail ne dit rien ${subject(case, w.claim, witness)}. Relis les autres phrases."
        }
    }

    /** Le menteur démasqué, et la preuve. */
    fun solved(
        case: Case,
        liar: Int,
        key: Int,
    ): String = "${case.witnesses[liar].name} a menti. ${shows(case, key, contradicted(case, key))}"

    /** Indice 1 : de quoi parle chaque témoin, pour vérifier chaque phrase. */
    fun method(case: Case): String {
        val parts = case.witnesses.mapIndexed { i, w -> "${w.name} ${if (i == 0) "parle " else ""}${subject(case, w.claim, i)}" }
        if (parts.size == 1) {
            val w = case.witnesses[0]
            return "${parts[0]} : cherche sur la photo ce qui [le|la] contredit.".let { Phrases.fill(it, w.gender) }
        }
        return "${parts.dropLast(1).joinToString(", ")} et ${parts.last()} : vérifie chaque phrase sur la photo."
    }

    /** Indice 2 : la loupe resserre la zone. */
    fun zone(
        case: Case,
        key: Int,
    ): String {
        val where =
            when (case.items[key].zone) {
                Zone.SKY -> "du ciel"
                Zone.WALL -> "des façades"
                Zone.PERSON -> "des gens"
                Zone.GROUND -> "du sol"
            }
        return "Regarde du côté $where : un détail y dément un témoin."
    }

    /** Indice 3, une fois le détail trouvé : quel sujet il touche. */
    fun compare(
        case: Case,
        found: Int,
    ): String {
        val fact = contradicted(case, found)
        val about =
            if (fact.topic.personal) {
                fill(Texts.SUBJECT_OTHER.getValue(fact.topic), case, fact.person)
            } else {
                Texts.SUBJECT.getValue(fact.topic)
            }
        return "${shows(case, found, fact)} Qui a parlé $about ?"
    }

    /** De quoi parle la phrase [f] dite par [speaker] : « de l’heure », « de son chapeau », « du chapeau d’Awa ». */
    fun subject(
        case: Case,
        f: Fact,
        speaker: Int,
    ): String =
        when {
            !f.topic.personal -> Texts.SUBJECT.getValue(f.topic)
            f.person == speaker -> fill(Texts.SUBJECT_SELF.getValue(f.topic), case, speaker)
            else -> fill(Texts.SUBJECT_OTHER.getValue(f.topic), case, f.person)
        }

    /** Le fait que montre [item] et qui contredit une phrase. */
    private fun contradicted(
        case: Case,
        item: Int,
    ): Fact {
        val element = case.items[item]
        val claim = case.witnesses.first { Rules.contradicts(element, it.claim) }.claim
        return element.reveals().first { it.sameSubject(claim) }
    }

    private fun sky(s: Sky): String {
        val light = if (s.night) "nuit noire" else "plein jour"
        return "Le ciel : $light, ${if (s.rain) "sous la pluie" else "temps sec"}."
    }

    private fun person(
        case: Case,
        fact: Fact,
    ): String = fill(Texts.SHOWN_PERSON.getValue(fact.topic)[fact.value], case, fact.person)

    private fun fill(
        template: String,
        case: Case,
        witness: Int,
    ): String = case.witnesses[witness].let { Phrases.fill(template, it.gender, it.name) }
}
