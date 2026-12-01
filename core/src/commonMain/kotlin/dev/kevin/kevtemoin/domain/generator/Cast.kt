package dev.kevin.kevtemoin.domain.generator

import dev.kevin.kevtemoin.domain.model.Box
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Held
import dev.kevin.kevtemoin.domain.model.Look
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kit.random.Mulberry32

/** Les gens du quartier : prénoms d'Afrique de l'Ouest et centrale, et leur allure tirée au sort. */
object Cast {
    val NAMES: List<Pair<String, Gender>> =
        listOf(
            "Awa" to Gender.F,
            "Kofi" to Gender.M,
            "Fatou" to Gender.F,
            "Moussa" to Gender.M,
            "Binta" to Gender.F,
            "Ibrahim" to Gender.M,
            "Esi" to Gender.F,
            "Yao" to Gender.M,
            "Ngozi" to Gender.F,
            "Chidi" to Gender.M,
            "Rokia" to Gender.F,
            "Seydou" to Gender.M,
            "Coumba" to Gender.F,
            "Landry" to Gender.M,
            "Habiba" to Gender.F,
            "Thierno" to Gender.M,
            "Mariam" to Gender.F,
            "Patrice" to Gender.M,
            "Djeneba" to Gender.F,
            "Ousmane" to Gender.M,
            "Grâce" to Gender.F,
            "Bakary" to Gender.M,
            "Adjoa" to Gender.F,
            "Hervé" to Gender.M,
            "Kadi" to Gender.F,
            "Issa" to Gender.M,
            "Salimata" to Gender.F,
            "Wilfried" to Gender.M,
        )

    const val SKINS = 4
    const val OUTFITS = 6
    const val PATTERNS = 4
    const val STYLES = 3

    /** [count] prénoms d'initiales toutes différentes (le joueur les reconnaît à leur badge). */
    fun names(
        count: Int,
        rng: Mulberry32,
    ): List<Pair<String, Gender>> {
        val picked = ArrayList<Pair<String, Gender>>()
        for (candidate in shuffle(NAMES, rng)) {
            if (picked.none { it.first.first() == candidate.first.first() }) picked += candidate
            if (picked.size == count) break
        }
        return picked
    }

    fun look(rng: Mulberry32): Look = Look(rng.nextInt(SKINS), rng.nextInt(OUTFITS), rng.nextInt(PATTERNS), rng.nextInt(STYLES))

    /** Une personne tirée au sort ; [wetChance] dépend de la pluie et du quartier. */
    fun person(
        witness: Int,
        box: Box,
        wetChance: Double,
        rng: Mulberry32,
    ): Person {
        val held = if (rng.next() < 0.4) Held.RIEN else Held.entries[1 + rng.nextInt(Held.entries.size - 1)]
        return Person(
            witness = witness,
            look = look(rng),
            hat = rng.next() < 0.4,
            glasses = rng.next() < 0.3,
            held = held,
            bandage = rng.next() < 0.2,
            wet = rng.next() < wetChance,
            box = box,
        )
    }

    /** Un passant : il habite la photo mais ne témoigne pas. */
    fun passerby(
        box: Box,
        rng: Mulberry32,
    ): Person = person(Facts.NOBODY, box, 0.0, rng)
}
