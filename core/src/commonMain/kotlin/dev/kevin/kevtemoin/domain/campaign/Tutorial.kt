package dev.kevin.kevtemoin.domain.campaign

import dev.kevin.kevtemoin.domain.generator.Layout
import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Clock
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Goat
import dev.kevin.kevtemoin.domain.model.Held
import dev.kevin.kevtemoin.domain.model.Lamp
import dev.kevin.kevtemoin.domain.model.Look
import dev.kevin.kevtemoin.domain.model.Moto
import dev.kevin.kevtemoin.domain.model.Person
import dev.kevin.kevtemoin.domain.model.Quarter
import dev.kevin.kevtemoin.domain.model.Shop
import dev.kevin.kevtemoin.domain.model.Sky
import dev.kevin.kevtemoin.domain.model.TeaTray
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Window
import dev.kevin.kevtemoin.domain.model.Witness
import dev.kevin.kevtemoin.domain.model.Zone

/**
 * Les quatre premières affaires, faites main : une règle à la fois, apprise en jouant.
 *  1. Un seul témoin : toucher le détail qui le contredit suffit (un geste).
 *  2. Le détail est déjà entouré : il reste à désigner le menteur parmi trois.
 *  3. Trouver le détail, puis désigner le menteur.
 *  4. Deux vérités vérifiables brouillent les pistes : l'indice apprend à raisonner.
 */
internal object Tutorial {
    private fun person(
        witness: Int,
        slot: Int,
        look: Look,
        hat: Boolean = false,
        held: Held = Held.RIEN,
    ) = Person(witness, look, hat, glasses = false, held = held, bandage = false, wet = false, box = Layout.at(Zone.PERSON, slot))

    private fun said(
        name: String,
        gender: Gender,
        topic: Topic,
        value: Int,
        variant: Int = 0,
    ) = Witness(name, gender, Fact(topic, value), variant)

    private val DAY = Sky(night = false, rain = false, box = Layout.SKY)

    val CASES: List<Case> =
        listOf(
            Case(
                Quarter.MARCHE,
                listOf(
                    DAY,
                    Clock(10, Layout.at(Zone.WALL, 1)),
                    TeaTray(true, Layout.at(Zone.GROUND, 2)),
                    person(0, 2, Look(1, 0, 0, 1), held = Held.PANIER),
                ),
                listOf(said("Awa", Gender.F, Topic.HEURE, 8)),
            ),
            Case(
                Quarter.MARCHE,
                listOf(
                    DAY,
                    Lamp(false, Layout.at(Zone.WALL, 0)),
                    Shop(true, Layout.at(Zone.WALL, 2)),
                    TeaTray(true, Layout.at(Zone.GROUND, 1)),
                    person(0, 0, Look(2, 1, 1, 0), hat = true),
                    person(1, 1, Look(0, 3, 2, 2), held = Held.SAC),
                    person(2, 3, Look(3, 4, 3, 1)),
                ),
                listOf(
                    said("Kofi", Gender.M, Topic.BOUTIQUE, Facts.NO),
                    said("Fatou", Gender.F, Topic.METEO, Facts.NO, 1),
                    said("Moussa", Gender.M, Topic.THE, Facts.YES),
                ),
                given = true,
            ),
            Case(
                Quarter.MARCHE,
                listOf(
                    Sky(night = false, rain = true, box = Layout.SKY),
                    Lamp(true, Layout.at(Zone.WALL, 3)),
                    Clock(4, Layout.at(Zone.WALL, 1)),
                    Goat(Layout.at(Zone.GROUND, 0)),
                    person(0, 1, Look(0, 2, 0, 2), held = Held.TELEPHONE),
                    person(1, 2, Look(2, 5, 1, 0), hat = true),
                    person(2, 3, Look(1, 1, 2, 1)),
                ),
                listOf(
                    said("Binta", Gender.F, Topic.METEO, Facts.NO),
                    said("Yao", Gender.M, Topic.HEURE, 4, 1),
                    said("Esi", Gender.F, Topic.MOTO, Facts.NO),
                ),
            ),
            Case(
                Quarter.MARCHE,
                listOf(
                    DAY,
                    Window(true, Layout.at(Zone.WALL, 0)),
                    Clock(11, Layout.at(Zone.WALL, 2)),
                    TeaTray(true, Layout.at(Zone.GROUND, 1)),
                    Moto(Layout.at(Zone.GROUND, 3)),
                    person(0, 0, Look(3, 0, 3, 0), hat = true),
                    person(1, 2, Look(1, 4, 0, 2), held = Held.PANIER),
                    person(2, 3, Look(2, 2, 1, 1)),
                ),
                listOf(
                    said("Ibrahim", Gender.M, Topic.VITRE, Facts.YES),
                    said("Ngozi", Gender.F, Topic.THE, Facts.YES, 1),
                    said("Chidi", Gender.M, Topic.MOTO, Facts.NO),
                ),
            ),
        )
}
