package dev.kevin.kevtemoin.domain.text

import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone

/**
 * Une personne citée dans une phrase : son prénom d'origine (qui sert d'identifiant, la langue affichée
 * le translittère) et son genre grammatical (accords).
 */
data class Who(
    val name: String,
    val gender: Gender,
)

/** Ce que montre un détail de la photo, sans un mot : chaque langue en fait sa phrase. */
sealed interface Shown {
    /** Le ciel : jour ou nuit, sec ou pluie. */
    data class Weather(
        val night: Boolean,
        val rain: Boolean,
    ) : Shown

    /** L'horloge (heure de 1 à 12). */
    data class Time(
        val hour: Int,
    ) : Shown

    /** Une quantité comptée sur la photo (poulets, poissons, ballons). */
    data class Count(
        val topic: Topic,
        val n: Int,
    ) : Shown

    /** Ce que porte ou tient la personne [who]. */
    data class Look(
        val topic: Topic,
        val value: Int,
        val who: Who,
    ) : Shown

    /** L'état d'un objet du lieu (boutique, vitre, lampe, thé, moto, chèvre). */
    data class Thing(
        val topic: Topic,
        val value: Int,
    ) : Shown
}

/** De quoi parle une phrase : du lieu, de celui qui parle, ou d'un autre témoin. */
sealed interface About {
    val topic: Topic

    data class Place(
        override val topic: Topic,
    ) : About

    data class Own(
        override val topic: Topic,
        val speaker: Who,
    ) : About

    data class Other(
        override val topic: Topic,
        val who: Who,
    ) : About
}

/** Ce qu'affirme un témoin : un sujet, une valeur ; [about] dit de qui (ou de quoi) il parle. */
data class Statement(
    val about: About,
    val value: Int,
)

/**
 * Tout ce que le jeu dit au joueur, sous forme de données : les phrases des témoins et les explications
 * de l'inspectrice. Aucune règle ne lit ces lignes ; c'est l'interface qui les met en mots dans la langue
 * choisie (voir `Lexicon`).
 */
sealed interface Line {
    /** La phrase d'un témoin, dans sa tournure [variant] (0 ou 1). */
    data class Claim(
        val statement: Statement,
        val variant: Int,
    ) : Line

    /** On a voulu accuser avant d'avoir trouvé la preuve. */
    data object NeedDetail : Line

    /** Un passant touché : il ne témoigne pas. */
    data object Passerby : Line

    /** Un témoin touché sur la photo, chez qui rien ne dément une phrase. */
    data class NothingOn(
        val who: Who,
    ) : Line

    /** Un détail dont aucun témoin ne parle. */
    data class Unmentioned(
        val shown: Shown,
    ) : Line

    /** Le détail qui cloche est trouvé. */
    data class Found(
        val shown: Shown,
    ) : Line

    /** Le détail touché donne raison au témoin [by]. */
    data class Confirmed(
        val shown: Shown,
        val by: Who,
    ) : Line

    /**
     * Le témoin [who], accusé à tort, disait vrai : le détail trouvé lui donne raison ([unrelated] nul),
     * ou ne dit rien du sujet [unrelated] de sa phrase.
     */
    data class Cleared(
        val who: Who,
        val unrelated: About?,
    ) : Line

    /** Le menteur démasqué, et la preuve. */
    data class Solved(
        val liar: Who,
        val proof: Shown,
    ) : Line

    /** Indice 1 : de quoi parle chaque témoin. */
    data class Method(
        val parts: List<Pair<Who, About>>,
    ) : Line

    /** Indice 2 : la zone de la photo où regarder. */
    data class Area(
        val zone: Zone,
    ) : Line

    /** Indice 3 : ce que montre le détail trouvé, et de quel sujet il faut chercher la phrase. */
    data class Compare(
        val shown: Shown,
        val about: About,
    ) : Line
}
