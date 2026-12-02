package dev.kevin.kevtemoin.domain

import dev.kevin.kevtemoin.SAMPLE
import dev.kevin.kevtemoin.SAMPLE_CLOCK
import dev.kevin.kevtemoin.SAMPLE_SHOP
import dev.kevin.kevtemoin.SAMPLE_TEA
import dev.kevin.kevtemoin.domain.campaign.Campaign
import dev.kevin.kevtemoin.domain.generator.Layout
import dev.kevin.kevtemoin.domain.model.Balloons
import dev.kevin.kevtemoin.domain.model.Cage
import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Facts
import dev.kevin.kevtemoin.domain.model.FishBasin
import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Held
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.About
import dev.kevin.kevtemoin.domain.text.Explain
import dev.kevin.kevtemoin.domain.text.Line
import dev.kevin.kevtemoin.domain.text.Statement
import dev.kevin.kevtemoin.domain.text.Who
import dev.kevin.kevtemoin.domain.text.lexicon.French
import dev.kevin.kevtemoin.domain.text.lexicon.Lexicons
import dev.kevin.kevtemoin.person
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Les phrases et les explications se lisent en bon français, sans trou ni marque oubliée. */
class TextTest {
    private val fr = Lexicons.of(AppLanguage.FRENCH)

    private fun say(line: Line): String = fr.render(line)

    private fun saying(
        case: Case,
        w: Int,
        fact: Fact,
    ): Case = case.copy(witnesses = case.witnesses.mapIndexed { i, x -> if (i == w) x.copy(claim = fact) else x })

    @Test
    fun `nombres - heures - elision et accords`() {
        assertEquals("1 heure", French.hours(1))
        assertEquals("10 heures", French.hours(10))
        assertEquals("aucun poulet", French.count(0, "poulet"))
        assertEquals("un seul poulet", French.count(1, "poulet"))
        assertEquals("trois poulets", French.count(3, "poulet"))
        assertEquals("9 poulets", French.count(9, "poulet"))
        assertEquals("d’Awa", French.de("Awa"))
        assertEquals("d’Habiba", French.de("Habiba"))
        assertEquals("de Yao", French.de("Yao"))
        assertEquals("de Kofi", French.de("Kofi"))
        assertEquals("de ", French.de(""))
        assertEquals("Esi était trempée.", fr.claim(Statement(About.Other(Topic.MOUILLE, Who("Esi", Gender.F)), 1), 0))
        assertEquals("Les mains d’Esi allaient très bien.", fr.claim(Statement(About.Other(Topic.BANDAGE, Who("Esi", Gender.F)), 0), 1))
        assertEquals("J’étais tout mouillé.", fr.claim(Statement(About.Own(Topic.MOUILLE, Who("Yao", Gender.M)), 1), 1))
    }

    @Test
    fun `les phrases des temoins - sur le lieu - sur soi - sur un autre`() {
        assertEquals("Il était 8 heures pile, j’ai regardé l’heure.", say(Explain.claim(SAMPLE, 0)))
        assertEquals("La boutique avait déjà baissé son rideau.", say(Explain.claim(SAMPLE, 1)))
        assertEquals("Je tenais un panier, c’est tout.", say(Explain.claim(SAMPLE, 2)))
        val other = saying(SAMPLE, 1, Fact(Topic.CHAPEAU, 1, 0)).let { c -> c.copy(witnesses = c.witnesses.map { it.copy(variant = 1) }) }
        assertEquals("Awa avait un chapeau sur la tête.", say(Explain.claim(other, 1)))
        for ((topic, noun) in listOf(Topic.POULETS to "poulet", Topic.POISSONS to "poisson", Topic.BALLONS to "ballon")) {
            val counted = saying(SAMPLE, 0, Fact(topic, 2))
            assertTrue(say(Explain.claim(counted, 0)).contains("deux ${noun}s"))
        }
    }

    @Test
    fun `ce que montre un detail - et pourquoi un toucher tombe a cote`() {
        assertEquals(
            "L’horloge marque 10 heures. Ça ne colle pas avec une des phrases : qui ment ?",
            say(Explain.found(SAMPLE, SAMPLE_CLOCK)),
        )
        assertEquals(
            "La boutique a baissé son rideau. Comme l’a dit Kofi : rien ne cloche ici.",
            say(Explain.missed(SAMPLE, SAMPLE_SHOP, 1)),
        )
        assertTrue(say(Explain.missed(SAMPLE, SAMPLE_TEA, null)).endsWith("Aucun témoin n’en parle."))
        assertEquals("Le ciel : plein jour, temps sec. Aucun témoin n’en parle.", say(Explain.describe(SAMPLE, 0)))
        assertEquals("Rien chez Awa ne dément une phrase.", say(Explain.describe(SAMPLE, 5)))
        val crowd = SAMPLE.copy(items = SAMPLE.items + person(Facts.NOBODY, 3))
        assertEquals("Un passant du quartier : il ne témoigne pas.", say(Explain.describe(crowd, crowd.items.lastIndex)))
        assertEquals("Moussa tient un panier.", fr.shown(Explain.shows(SAMPLE, 7, Fact(Topic.MAINS, Held.PANIER.ordinal, 2))))
    }

    @Test
    fun `les quantites se comptent sur la photo`() {
        val counted =
            SAMPLE.copy(
                items =
                    listOf(
                        Cage(1, Layout.at(Zone.GROUND, 0)),
                        FishBasin(3, Layout.at(Zone.GROUND, 1)),
                        Balloons(2, Layout.at(Zone.WALL, 1)),
                    ),
            )
        assertEquals("La cage contient un seul poulet.", fr.shown(Explain.shows(counted, 0, Fact(Topic.POULETS, 1))))
        assertEquals("La bassine contient trois poissons.", fr.shown(Explain.shows(counted, 1, Fact(Topic.POISSONS, 3))))
        assertEquals("On compte deux ballons au mur.", fr.shown(Explain.shows(counted, 2, Fact(Topic.BALLONS, 2))))
    }

    @Test
    fun `accuser a tort explique pourquoi le temoin disait vrai`() {
        val reread = " Relis les autres phrases."
        assertEquals("Kofi disait vrai : ce détail ne dit rien de la boutique.$reread", say(Explain.wrong(SAMPLE, SAMPLE_CLOCK, 1)))
        assertEquals("Moussa disait vrai : ce détail ne dit rien de ce qu’il tenait.$reread", say(Explain.wrong(SAMPLE, SAMPLE_CLOCK, 2)))
        assertEquals("Kofi disait vrai : ce détail lui donne raison. Relis les autres phrases.", say(Explain.wrong(SAMPLE, SAMPLE_SHOP, 1)))
        assertEquals("Awa a menti. L’horloge marque 10 heures.", say(Explain.solved(SAMPLE, 0, SAMPLE_CLOCK)))
    }

    @Test
    fun `les indices guident sans donner la reponse`() {
        assertEquals(
            "Awa parle de l’heure, Kofi de la boutique et Moussa de ce qu’il tenait : vérifie chaque phrase sur la photo.",
            say(Explain.method(SAMPLE)),
        )
        assertEquals("Awa parle de l’heure : cherche sur la photo ce qui la contredit.", say(Explain.method(Campaign.level(1))))
        assertEquals("Regarde du côté du ciel : un détail y dément un témoin.", say(Explain.zone(SAMPLE, 0)))
        assertTrue(say(Explain.zone(SAMPLE, SAMPLE_CLOCK)).contains("des façades"))
        assertTrue(say(Explain.zone(SAMPLE, 5)).contains("des gens"))
        assertTrue(say(Explain.zone(SAMPLE, SAMPLE_TEA)).contains("du sol"))
        assertEquals("L’horloge marque 10 heures. Qui a parlé de l’heure ?", say(Explain.compare(SAMPLE, SAMPLE_CLOCK)))
        val lie = saying(saying(SAMPLE, 0, Fact(Topic.HEURE, 10)), 2, Fact(Topic.MAINS, Held.SAC.ordinal, 2))
        assertEquals("Moussa tient un panier. Qui a parlé des mains de Moussa ?", say(Explain.compare(lie, 7)))
        assertEquals("du chapeau d’Awa", fr.about(Explain.subject(SAMPLE, Fact(Topic.CHAPEAU, 1, 0), 1)))
        assertEquals("de son pansement", fr.about(Explain.subject(SAMPLE, Fact(Topic.BANDAGE, 1, 1), 1)))
    }

    @Test
    fun `les explications de toute la campagne se lisent`() {
        (1..Campaign.LEVELS).map { Campaign.level(it) }.forEach { case ->
            val texts = listOf(say(Explain.method(case))) + case.items.indices.map { say(Explain.describe(case, it)) }
            texts.forEach { assertTrue(!it.contains('[') && !it.contains('%') && !it.contains("  "), it) }
        }
    }
}
