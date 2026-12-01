package dev.kevin.kevtemoin.domain.campaign

import dev.kevin.kevtemoin.domain.generator.CaseGenerator
import dev.kevin.kevtemoin.domain.generator.GenParams
import dev.kevin.kevtemoin.domain.generator.LieKind
import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Quarter

/** Une nouveauté de la campagne, annoncée à l'avance puis débloquée à son affaire. */
enum class Feature(
    val level: Int,
) {
    /** Les détails à compter (poulets, poissons, ballons). */
    COUNTING(11),

    /** Les témoins parlent d'eux-mêmes : chapeau, lunettes, mains, pansement, habits. */
    PEOPLE(21),

    /** Les témoins parlent des autres. */
    HEARSAY(31),

    /** Des passants sur la photo, qui ne témoignent pas. */
    PASSERBY(41),
}

/** Ce que la première affaire apprend (une règle à la fois, par l'action). */
enum class Lesson { TAP_DETAIL, ACCUSE, FIND_THEN_ACCUSE, HINT }

/**
 * La campagne : 60 affaires en 6 quartiers de 10. Les quatre premières sont faites main (elles
 * apprennent les règles), les autres sortent du générateur avec une graine choisie puis figée pour
 * suivre la courbe de difficulté. Après la 60e, les affaires continuent sans fin : pas de mur.
 */
object Campaign {
    const val LEVELS = 60
    const val STAGE = 10
    const val STAGES = LEVELS / STAGE

    fun level(number: Int): Case {
        require(number >= 1) { "Les affaires commencent à 1" }
        Tutorial.CASES.getOrNull(number - 1)?.let { return it }
        return CaseGenerator.generate(params(number), seed(number))
    }

    fun lesson(number: Int): Lesson? = Lesson.entries.getOrNull(number - 1)

    /** Quartier (0..5) de l'affaire ; au-delà de la campagne, le dernier. */
    fun stage(number: Int): Int = ((number - 1) / STAGE).coerceIn(0, STAGES - 1)

    /** Affaires corsées : la 5e et la 10e de chaque quartier (sauf au tout début). */
    fun isHard(number: Int): Boolean = number > STAGE / 2 && number % (STAGE / 2) == 0

    /** Nouveauté qui apparaît exactement à cette affaire. */
    fun unlockedAt(number: Int): Feature? = Feature.entries.firstOrNull { it.level == number }

    /** Affaires qu'il reste à résoudre avant le prochain coffre, une fois [won] résolues (1..10). */
    fun toNextChest(won: Int): Int = STAGE - won % STAGE

    /** Coffres ouverts après [won] affaires résolues. */
    fun chests(won: Int): Int = (won / STAGE).coerceAtMost(STAGES)

    fun seed(number: Int): Long = if (number <= LEVELS) Seeds.of(number) else ENDLESS_SEED + number

    /** Familles débloquées à l'affaire [number]. */
    fun unlocked(number: Int): Set<LieKind> =
        buildSet {
            add(LieKind.SCENE)
            if (number >= Feature.COUNTING.level) add(LieKind.COUNT)
            if (number >= Feature.PEOPLE.level) add(LieKind.PERSON)
            if (number >= Feature.HEARSAY.level) add(LieKind.HEARSAY)
        }

    /** Réglages du générateur : la photo se remplit de quartier en quartier, avec un répit après chaque affaire corsée. */
    fun params(number: Int): GenParams {
        val endless = number > LEVELS
        val stage = stage(number)
        val step = if (endless) STAGE - 1 else (number - 1) % STAGE
        val hard = isHard(number) || endless
        val base = STAGE_PARAMS[stage]
        val unlocked = unlocked(number)
        // À l'affaire où elle apparaît, la nouveauté est le mensonge : on la découvre en jouant.
        val fresh = unlockedAt(number)
        val lies =
            when (fresh) {
                Feature.COUNTING -> setOf(LieKind.COUNT)
                Feature.PEOPLE -> setOf(LieKind.PERSON)
                Feature.HEARSAY -> setOf(LieKind.HEARSAY)
                else -> unlocked
            }
        return base.copy(
            quarter = if (endless) Quarter.entries[number % Quarter.entries.size] else base.quarter,
            walls = (base.walls + if (hard) 1 else 0).coerceAtMost(MAX_SLOTS),
            grounds = (base.grounds + step / GROWTH).coerceAtMost(MAX_SLOTS),
            lies = lies,
            unlocked = unlocked,
            passerby = number >= Feature.PASSERBY.level,
            confirm = if (hard) 1.0 else base.confirm,
            subtle = base.subtle || (hard && stage >= SUBTLE_FROM),
        )
    }

    /**
     * Difficulté visée (voir `Difficulty.score`) : elle monte de 9 à 22 sur la campagne, grimpe aux
     * affaires corsées et redescend juste après (le répit).
     */
    fun target(number: Int): Int {
        val n = number.coerceIn(FIRST_GENERATED, LEVELS)
        val base = TARGET_FROM + (n - FIRST_GENERATED) * (TARGET_TO - TARGET_FROM) / (LEVELS - FIRST_GENERATED)
        return base + (if (isHard(n)) HARD_BONUS else 0) - (if (isHard(n - 1)) 1 else 0)
    }

    private const val FIRST_GENERATED = 5
    private const val TARGET_FROM = 9
    private const val TARGET_TO = 22
    private const val HARD_BONUS = 2
    private const val GROWTH = 4
    private const val MAX_SLOTS = 4
    private const val SUBTLE_FROM = 3
    private const val ENDLESS_SEED = 7_000_000L

    private val STAGE_PARAMS =
        listOf(
            GenParams(Quarter.MARCHE, walls = 1, grounds = 1, confirm = 0.4),
            GenParams(Quarter.CARREFOUR, walls = 2, grounds = 1, confirm = 0.5),
            GenParams(Quarter.MARIAGE, walls = 2, grounds = 2, confirm = 0.6),
            GenParams(Quarter.ECOLE, walls = 2, grounds = 2, confirm = 0.7),
            GenParams(Quarter.PORT, walls = 3, grounds = 2, confirm = 0.8, subtle = true),
            GenParams(Quarter.NUIT, walls = 3, grounds = 3, confirm = 0.9, subtle = true),
        )
}
