package dev.kevin.kevtemoin.domain.generator

import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.Item
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.TopicKind
import dev.kevin.kit.random.Mulberry32

/** De quoi peut être fait le mensonge (et, une fois débloqué, les phrases honnêtes). */
enum class LieKind {
    /** Le lieu : ciel, horloge, boutique, vitre, lampe, thé, moto, chèvre. */
    SCENE,

    /** Une quantité : poulets, poissons, ballons. */
    COUNT,

    /** Le témoin parle de lui-même : son chapeau, ses mains… */
    PERSON,

    /** Le témoin parle d'un autre témoin. */
    HEARSAY,
}

/** Le choix des phrases : un mensonge démenti par un seul détail, et des vérités qui brouillent les pistes. */
internal object Claims {
    /** Faits visibles que le témoin [speaker] peut affirmer, pour les familles [kinds]. */
    fun visible(
        items: List<Item>,
        speaker: Int,
        kinds: Set<LieKind>,
    ): List<Fact> =
        items.flatMap { it.reveals() }.filter { f ->
            when {
                f.topic.kind == TopicKind.SCENE -> LieKind.SCENE in kinds
                f.topic.kind == TopicKind.COUNT -> LieKind.COUNT in kinds
                f.person == speaker -> LieKind.PERSON in kinds
                else -> LieKind.HEARSAY in kinds && f.person != Facts.NOBODY
            }
        }

    /** Une fausse valeur pour le fait vrai [truth] ; [subtle] : à un cran près (heure, quantité). */
    fun lie(
        truth: Fact,
        subtle: Boolean,
        rng: Mulberry32,
    ): Fact? {
        val t = truth.topic
        val value =
            when {
                t == Topic.HEURE -> {
                    val step = if (subtle) 1 + rng.nextInt(2) else 3 + rng.nextInt(3)
                    val sign = if (rng.next() < 0.5) -1 else 1
                    (truth.value - 1 + sign * step).mod(12) + 1
                }
                t.kind == TopicKind.COUNT -> {
                    val step = if (subtle) 1 else 2
                    listOf(truth.value + step, truth.value - step).filter { it in t.min until t.values }.randomOf(rng)
                }
                t.presence -> Facts.NO
                t == Topic.MAINS -> (0 until t.values).filter { it != truth.value }.randomOf(rng)
                else -> 1 - truth.value
            } ?: return null
        return truth.copy(value = value)
    }

    /**
     * Une phrase vraie que la photo ne peut pas vérifier : l'heure sans horloge, l'absence d'une moto
     * ou d'une chèvre qui n'est pas là. `null` s'il n'y en a plus de libre.
     */
    fun unseen(
        items: List<Item>,
        used: List<Fact>,
        rng: Mulberry32,
    ): Fact? {
        val shown = items.flatMap { it.reveals() }.map { it.topic }.toSet()
        val options =
            listOf(Topic.HEURE, Topic.MOTO, Topic.CHEVRE)
                .filter { it !in shown && used.none { u -> u.topic == it } }
        val topic = options.randomOf(rng) ?: return null
        return Fact(topic, if (topic == Topic.HEURE) 1 + rng.nextInt(12) else Facts.NO)
    }

    /** Témoins d'une photo, par numéro. */
    fun witnesses(items: List<Item>): List<Int> = items.filterIsInstance<Person>().map { it.witness }.filter { it != Facts.NOBODY }
}

internal fun <T> List<T>.randomOf(rng: Mulberry32): T? = if (isEmpty()) null else this[rng.nextInt(size)]
