package dev.kevin.kevtemoin.domain.model

/** Les six quartiers de la campagne : chacun a son décor et ses objets. */
enum class Quarter { MARCHE, CARREFOUR, MARIAGE, ECOLE, PORT, NUIT }

/** Genre grammatical d'un personnage (accords des phrases : « sûr », « sûre »). */
enum class Gender { F, M }

/** Familles de sujets : elles s'ouvrent une à une dans la campagne. */
enum class TopicKind {
    /** Ce que montre le lieu : ciel, horloge, boutique, vitre, lampe, thé, moto, chèvre. */
    SCENE,

    /** Ce qui se compte : poulets, poissons, ballons. */
    COUNT,

    /** Ce que porte une personne : chapeau, lunettes, mains, pansement, habits mouillés. */
    PERSON,
}

/**
 * Ce dont un témoin peut parler. Les valeurs vont de 0 à [values] - 1 ; pour les sujets oui / non,
 * 1 veut dire « oui » (nuit, pluie, fermée, cassée, allumée, servi, présente, porté…).
 */
enum class Topic(
    val values: Int,
    val kind: TopicKind = TopicKind.SCENE,
) {
    /** Heure de 1 à 12. */
    HEURE(13),

    /** 0 jour, 1 nuit. */
    MOMENT(2),

    /** 0 temps sec, 1 pluie. */
    METEO(2),

    /** 0 ouverte, 1 rideau baissé. */
    BOUTIQUE(2),

    /** 0 intacte, 1 cassée. */
    VITRE(2),

    /** 0 éteinte, 1 allumée. */
    LAMPE(2),

    /** 0 verres vides, 1 thé servi et fumant. */
    THE(2),
    POULETS(Facts.MAX_COUNT + 1, TopicKind.COUNT),
    POISSONS(Facts.MAX_COUNT + 1, TopicKind.COUNT),
    BALLONS(Facts.MAX_COUNT + 1, TopicKind.COUNT),

    /** 0 absente, 1 présente : l'absence se voit aussi sur la photo. */
    MOTO(2),
    CHEVRE(2),
    CHAPEAU(2, TopicKind.PERSON),
    LUNETTES(2, TopicKind.PERSON),

    /** Ce que la personne tient : voir [Held]. */
    MAINS(Held.entries.size, TopicKind.PERSON),
    BANDAGE(2, TopicKind.PERSON),
    MOUILLE(2, TopicKind.PERSON),
    ;

    val personal: Boolean get() = kind == TopicKind.PERSON

    /** Sujet dont l'absence se voit : dire « il y avait une moto » quand il n'y en a pas est contredit par toute la photo. */
    val presence: Boolean get() = this == MOTO || this == CHEVRE

    /** Plus petite valeur permise (1 pour l'heure et les quantités). */
    val min: Int get() = if (this == HEURE || kind == TopicKind.COUNT) 1 else 0
}

/** Ce qu'une personne tient dans les mains. */
enum class Held { RIEN, PANIER, SAC, TELEPHONE }

/**
 * Un fait : le sujet [topic] vaut [value]. Pour un sujet personnel, [person] est le numéro du témoin
 * concerné ; sinon [Facts.NOBODY].
 */
data class Fact(
    val topic: Topic,
    val value: Int,
    val person: Int = Facts.NOBODY,
) {
    /** Même sujet, même personne : deux faits qui parlent de la même chose. */
    fun sameSubject(other: Fact): Boolean = topic == other.topic && person == other.person
}

object Facts {
    const val NOBODY = -1
    const val MAX_COUNT = 5
    const val YES = 1
    const val NO = 0
}
