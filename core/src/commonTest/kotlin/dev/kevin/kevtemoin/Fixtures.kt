package dev.kevin.kevtemoin

import dev.kevin.kevtemoin.domain.generator.Layout
import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Clock
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Held
import dev.kevin.kevtemoin.domain.model.Item
import dev.kevin.kevtemoin.domain.model.Look
import dev.kevin.kevtemoin.domain.model.Moto
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kevtemoin.domain.model.Progress
import dev.kevin.kevtemoin.domain.model.Quarter
import dev.kevin.kevtemoin.domain.model.Shop
import dev.kevin.kevtemoin.domain.model.Sky
import dev.kevin.kevtemoin.domain.model.TeaTray
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Witness
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Progression en mémoire pour les tests ; [fail] simule un stockage plein. */
class FakeProgressRepository(
    start: Progress = Progress(),
    var fail: Boolean = false,
) : ProgressRepository {
    private val state = MutableStateFlow(start)
    override val progress: StateFlow<Progress> = state

    override fun update(transform: (Progress) -> Progress): Boolean {
        state.value = transform(state.value).let { it.copy(writes = it.writes + 1) }
        return !fail
    }

    override fun reset() {
        state.value = Progress()
    }
}

val LOOK = Look(0, 0, 0, 0)

fun person(
    witness: Int,
    slot: Int,
    hat: Boolean = false,
    held: Held = Held.RIEN,
    wet: Boolean = false,
) = Person(witness, LOOK, hat, glasses = false, held = held, bandage = false, wet = wet, box = Layout.at(Zone.PERSON, slot))

fun witness(
    name: String,
    topic: Topic,
    value: Int,
    person: Int = Facts.NOBODY,
    gender: Gender = Gender.F,
) = Witness(name, gender, Fact(topic, value, person))

val DAY = Sky(night = false, rain = false, box = Layout.SKY)

/**
 * Affaire d'école : 0 ciel, 1 horloge (10 h), 2 boutique fermée, 3 thé servi, 4 moto, 5..7 témoins.
 * Awa ment sur l'heure (8 h) ; Kofi dit vrai sur la boutique ; Moussa dit vrai sur son panier.
 */
val SAMPLE_ITEMS: List<Item> =
    listOf(
        DAY,
        Clock(10, Layout.at(Zone.WALL, 0)),
        Shop(true, Layout.at(Zone.WALL, 2)),
        TeaTray(true, Layout.at(Zone.GROUND, 1)),
        Moto(Layout.at(Zone.GROUND, 3)),
        person(0, 0, hat = true),
        person(1, 1),
        person(2, 2, held = Held.PANIER),
    )

val SAMPLE =
    Case(
        Quarter.MARCHE,
        SAMPLE_ITEMS,
        listOf(
            witness("Awa", Topic.HEURE, 8),
            witness("Kofi", Topic.BOUTIQUE, Facts.YES, gender = Gender.M),
            witness("Moussa", Topic.MAINS, Held.PANIER.ordinal, person = 2, gender = Gender.M),
        ),
    )

const val SAMPLE_CLOCK = 1
const val SAMPLE_SHOP = 2
const val SAMPLE_TEA = 3
const val SAMPLE_MOTO = 4
