package dev.kevin.kevtemoin.domain.generator

import dev.kevin.kevtemoin.domain.model.Balloons
import dev.kevin.kevtemoin.domain.model.Box
import dev.kevin.kevtemoin.domain.model.Cage
import dev.kevin.kevtemoin.domain.model.Clock
import dev.kevin.kevtemoin.domain.model.FishBasin
import dev.kevin.kevtemoin.domain.model.Goat
import dev.kevin.kevtemoin.domain.model.Item
import dev.kevin.kevtemoin.domain.model.Lamp
import dev.kevin.kevtemoin.domain.model.Moto
import dev.kevin.kevtemoin.domain.model.Quarter
import dev.kevin.kevtemoin.domain.model.Shop
import dev.kevin.kevtemoin.domain.model.TeaTray
import dev.kevin.kevtemoin.domain.model.Window
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kit.random.Mulberry32

/** Les objets que le générateur sait poser, avec leur étage. */
enum class Kind(
    val zone: Zone,
    val counted: Boolean = false,
) {
    CLOCK(Zone.WALL),
    SHOP(Zone.WALL),
    WINDOW(Zone.WALL),
    LAMP(Zone.WALL),
    BALLOONS(Zone.WALL, counted = true),
    TEA(Zone.GROUND),
    CAGE(Zone.GROUND, counted = true),
    FISH(Zone.GROUND, counted = true),
    MOTO(Zone.GROUND),
    GOAT(Zone.GROUND),
}

/**
 * La mise en page de toutes les photos : un ciel en bandeau, quatre places sur les façades, quatre
 * personnes debout devant, quatre places au sol. Les places sont assez grandes pour le doigt et
 * assez écartées pour ne jamais se chevaucher, même décalées un peu au hasard.
 */
object Layout {
    val SKY = Box(50f, 9f, 100f, 18f)
    private val WALL_X = listOf(15f, 38.3f, 61.7f, 85f)
    private val PERSON_X = listOf(13f, 37.7f, 62.3f, 87f)
    private val GROUND_X = listOf(12f, 37.3f, 62.7f, 88f)
    private const val WALL_Y = 34f
    private const val PERSON_Y = 62f
    private const val GROUND_Y = 86f
    private const val JITTER_X = 2f
    private const val JITTER_Y = 1.5f

    const val SLOTS = 4

    /** Les quatre places d'un étage, dans un ordre et avec un décalage tirés au sort. */
    fun slots(
        zone: Zone,
        rng: Mulberry32,
    ): List<Box> {
        val (xs, y, w, h) =
            when (zone) {
                Zone.WALL -> Quad(WALL_X, WALL_Y, 16f, 15f)
                Zone.PERSON -> Quad(PERSON_X, PERSON_Y, 16f, 24f)
                Zone.GROUND -> Quad(GROUND_X, GROUND_Y, 18f, 15f)
                Zone.SKY -> return listOf(SKY)
            }
        val boxes = xs.map { x -> Box(x + jitter(rng, JITTER_X), y + jitter(rng, JITTER_Y), w, h) }
        return shuffle(boxes, rng)
    }

    /** Une place fixe (niveaux faits main) : étage et rang de gauche à droite. */
    fun at(
        zone: Zone,
        index: Int,
    ): Box =
        when (zone) {
            Zone.WALL -> Box(WALL_X[index], WALL_Y, 16f, 15f)
            Zone.PERSON -> Box(PERSON_X[index], PERSON_Y, 16f, 24f)
            Zone.GROUND -> Box(GROUND_X[index], GROUND_Y, 18f, 15f)
            Zone.SKY -> SKY
        }

    private data class Quad(
        val xs: List<Float>,
        val y: Float,
        val w: Float,
        val h: Float,
    )

    private fun jitter(
        rng: Mulberry32,
        amount: Float,
    ): Float = ((rng.next() * 2 - 1) * amount).toFloat()
}

/** Les objets de chaque quartier : le décor dit où l'on est, les objets disent ce qui s'y est passé. */
object Catalog {
    fun kinds(quarter: Quarter): List<Kind> =
        when (quarter) {
            Quarter.MARCHE -> listOf(Kind.CLOCK, Kind.SHOP, Kind.LAMP, Kind.WINDOW, Kind.TEA, Kind.CAGE, Kind.FISH, Kind.GOAT, Kind.MOTO)
            Quarter.CARREFOUR -> listOf(Kind.CLOCK, Kind.SHOP, Kind.WINDOW, Kind.LAMP, Kind.TEA, Kind.MOTO, Kind.GOAT, Kind.CAGE)
            Quarter.MARIAGE -> listOf(Kind.BALLOONS, Kind.LAMP, Kind.CLOCK, Kind.WINDOW, Kind.TEA, Kind.GOAT, Kind.MOTO, Kind.CAGE)
            Quarter.ECOLE -> listOf(Kind.CLOCK, Kind.WINDOW, Kind.LAMP, Kind.BALLOONS, Kind.SHOP, Kind.TEA, Kind.GOAT, Kind.MOTO, Kind.CAGE)
            Quarter.PORT -> listOf(Kind.LAMP, Kind.CLOCK, Kind.SHOP, Kind.WINDOW, Kind.FISH, Kind.CAGE, Kind.TEA, Kind.MOTO)
            Quarter.NUIT -> listOf(Kind.LAMP, Kind.SHOP, Kind.WINDOW, Kind.CLOCK, Kind.BALLOONS, Kind.TEA, Kind.MOTO, Kind.GOAT, Kind.CAGE)
        }

    /** Chance qu'il fasse nuit sur la photo, selon le quartier. */
    fun nightChance(quarter: Quarter): Double =
        when (quarter) {
            Quarter.NUIT -> 1.0
            Quarter.MARIAGE -> 0.5
            Quarter.PORT -> 0.25
            else -> 0.0
        }

    /** Pose un objet de sorte [kind] dans [box], dans un état tiré au sort (cohérent avec la nuit). */
    fun make(
        kind: Kind,
        box: Box,
        night: Boolean,
        rng: Mulberry32,
    ): Item =
        when (kind) {
            Kind.CLOCK -> Clock(1 + rng.nextInt(12), box)
            Kind.SHOP -> Shop(rng.next() < if (night) 0.7 else 0.4, box)
            Kind.WINDOW -> Window(rng.next() < 0.4, box)
            Kind.LAMP -> Lamp(rng.next() < if (night) 0.75 else 0.25, box)
            Kind.BALLOONS -> Balloons(2 + rng.nextInt(4), box)
            Kind.TEA -> TeaTray(rng.next() < 0.5, box)
            Kind.CAGE -> Cage(1 + rng.nextInt(5), box)
            Kind.FISH -> FishBasin(2 + rng.nextInt(4), box)
            Kind.MOTO -> Moto(box)
            Kind.GOAT -> Goat(box)
        }
}

/** Mélange de Fisher-Yates, reproductible. */
fun <T> shuffle(
    list: List<T>,
    rng: Mulberry32,
): List<T> {
    val out = list.toMutableList()
    for (i in out.lastIndex downTo 1) {
        val j = rng.nextInt(i + 1)
        val t = out[i]
        out[i] = out[j]
        out[j] = t
    }
    return out
}
