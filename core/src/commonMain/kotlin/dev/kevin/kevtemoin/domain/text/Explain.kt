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
import dev.kevin.kevtemoin.domain.rules.Rules

/**
 * Tout ce que l'inspectrice explique : ce que montre un détail, pourquoi un toucher tombe à côté,
 * pourquoi un témoin disait vrai, et les indices qui guident le raisonnement sans jouer à ta place.
 * Tout sort en données ([Line]) : la langue affichée n'entre jamais dans le jeu.
 */
object Explain {
    /** Le témoin [w] comme on le cite. */
    fun who(
        case: Case,
        w: Int,
    ): Who = case.witnesses[w].let { Who(it.name, it.gender) }

    /** La phrase du témoin [w], telle qu'il la dit. */
    fun claim(
        case: Case,
        w: Int,
    ): Line.Claim {
        val witness = case.witnesses[w]
        return Line.Claim(Statement(subject(case, witness.claim, w), witness.claim.value), witness.variant.coerceIn(0, 1))
    }

    /** Ce que montre l'élément [item] à propos du fait [fact]. */
    fun shows(
        case: Case,
        item: Int,
        fact: Fact,
    ): Shown {
        val element = case.items[item]
        return when {
            element is Sky -> Shown.Weather(element.night, element.rain)
            fact.topic == Topic.HEURE -> Shown.Time(fact.value)
            element is Cage -> Shown.Count(Topic.POULETS, element.count)
            element is FishBasin -> Shown.Count(Topic.POISSONS, element.count)
            element is Balloons -> Shown.Count(Topic.BALLONS, element.count)
            fact.topic.personal -> Shown.Look(fact.topic, fact.value, who(case, fact.person))
            else -> Shown.Thing(fact.topic, fact.value)
        }
    }

    /** Description d'un élément dont aucune phrase ne parle. */
    fun describe(
        case: Case,
        item: Int,
    ): Line {
        val element = case.items[item]
        return when {
            element is Person && element.witness == Facts.NOBODY -> Line.Passerby
            element is Person -> Line.NothingOn(who(case, element.witness))
            else -> Line.Unmentioned(shows(case, item, element.reveals().first()))
        }
    }

    /** Le détail [item] contredit une phrase. */
    fun found(
        case: Case,
        item: Int,
    ): Line = Line.Found(shows(case, item, contradicted(case, item)))

    /** Le détail [item] ne contredit personne ; s'il donne raison à [confirms], on le dit. */
    fun missed(
        case: Case,
        item: Int,
        confirms: Int?,
    ): Line {
        if (confirms == null) return describe(case, item)
        return Line.Confirmed(shows(case, item, case.witnesses[confirms].claim), who(case, confirms))
    }

    /** Le témoin [witness], accusé à tort à partir du détail [found], disait vrai. */
    fun wrong(
        case: Case,
        found: Int,
        witness: Int,
    ): Line {
        val w = case.witnesses[witness]
        val unrelated = if (Rules.confirms(case.items[found], w.claim)) null else subject(case, w.claim, witness)
        return Line.Cleared(who(case, witness), unrelated)
    }

    /** Le menteur démasqué, et la preuve. */
    fun solved(
        case: Case,
        liar: Int,
        key: Int,
    ): Line = Line.Solved(who(case, liar), shows(case, key, contradicted(case, key)))

    /** Indice 1 : de quoi parle chaque témoin, pour vérifier chaque phrase. */
    fun method(case: Case): Line = Line.Method(case.witnesses.indices.map { who(case, it) to subject(case, case.witnesses[it].claim, it) })

    /** Indice 2 : la loupe resserre la zone. */
    fun zone(
        case: Case,
        key: Int,
    ): Line = Line.Area(case.items[key].zone)

    /** Indice 3, une fois le détail trouvé : quel sujet il touche. */
    fun compare(
        case: Case,
        found: Int,
    ): Line {
        val fact = contradicted(case, found)
        val about = if (fact.topic.personal) About.Other(fact.topic, who(case, fact.person)) else About.Place(fact.topic)
        return Line.Compare(shows(case, found, fact), about)
    }

    /** De quoi parle la phrase [f] dite par [speaker] : l'heure, son chapeau, le chapeau d'Awa. */
    fun subject(
        case: Case,
        f: Fact,
        speaker: Int,
    ): About =
        when {
            !f.topic.personal -> About.Place(f.topic)
            f.person == speaker -> About.Own(f.topic, who(case, speaker))
            else -> About.Other(f.topic, who(case, f.person))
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
}
