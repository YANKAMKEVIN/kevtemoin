package dev.kevin.kevtemoin.domain.campaign

import dev.kevin.kevtemoin.domain.generator.CaseGenerator
import dev.kevin.kevtemoin.domain.generator.GenParams
import dev.kevin.kevtemoin.domain.generator.LieKind
import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Quarter

/** L'affaire du jour : une par jour, la même pour tout le monde (la graine est le jour). */
object Daily {
    /** Réglages du jour : un quartier qui tourne, une photo bien remplie, toutes les familles de mensonges. */
    fun params(day: Long): GenParams =
        GenParams(
            quarter = Quarter.entries[(day % Quarter.entries.size).toInt()],
            walls = 3,
            grounds = 2,
            passerby = true,
            lies = LieKind.entries.toSet(),
            unlocked = LieKind.entries.toSet(),
            confirm = 0.8,
            subtle = day % 2 == 0L,
        )

    fun level(day: Long): Case = CaseGenerator.generate(params(day), DAY_SEED + day)

    /** Série après une victoire le jour [day], sachant la dernière victoire [lastDay] et la série [streak]. */
    fun nextStreak(
        day: Long,
        lastDay: Long,
        streak: Int,
    ): Int =
        when (day) {
            lastDay -> streak
            lastDay + 1 -> streak + 1
            else -> 1
        }

    /** Série encore vivante le jour [day] (elle tombe si un jour entier a été sauté). */
    fun liveStreak(
        day: Long,
        lastDay: Long,
        streak: Int,
    ): Int = if (day - lastDay <= 1) streak else 0

    private const val DAY_SEED = 500_000L
}
