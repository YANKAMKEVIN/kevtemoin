package dev.kevin.kevtemoin.domain

import dev.kevin.kevtemoin.domain.campaign.Campaign
import dev.kevin.kevtemoin.domain.generator.Cast
import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.TopicKind
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.solver.Verifier
import dev.kevin.kevtemoin.domain.text.About
import dev.kevin.kevtemoin.domain.text.Explain
import dev.kevin.kevtemoin.domain.text.Line
import dev.kevin.kevtemoin.domain.text.Shown
import dev.kevin.kevtemoin.domain.text.Statement
import dev.kevin.kevtemoin.domain.text.Who
import dev.kevin.kevtemoin.domain.text.lexicon.Lexicon
import dev.kevin.kevtemoin.domain.text.lexicon.Lexicons
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.test.fail

/**
 * Couverture des langues : chaque langue met en mots CHAQUE phrase possible (tout sujet, toute valeur,
 * les deux tournures, les deux genres, chaque prénom), sans trou, sans marque oubliée, en citant la
 * bonne personne, et sans mot latin dans les écritures non latines.
 */
class LexiconTest {
    private val people = Cast.NAMES.map { (name, gender) -> Who(name, gender) }
    private val sample = listOf(Who("Awa", Gender.F), Who("Ibrahim", Gender.M), Who("Coumba", Gender.F), Who("Kofi", Gender.M))

    private fun values(topic: Topic) = topic.min until topic.values

    private val placeTopics = Topic.entries.filter { !it.personal }
    private val personTopics = Topic.entries.filter { it.personal }

    /** Tous les sujets de phrase possibles, avec la personne qu'ils citent. */
    private fun abouts(): List<About> =
        placeTopics.map { About.Place(it) } +
            personTopics.flatMap { t -> sample.flatMap { listOf(About.Own(t, it), About.Other(t, it)) } }

    /** Tout ce que peut montrer un détail. */
    private fun shown(): List<Shown> =
        listOf(true, false).flatMap { n -> listOf(true, false).map { r -> Shown.Weather(n, r) } } +
            values(Topic.HEURE).map { Shown.Time(it) } +
            Topic.entries.filter { it.kind == TopicKind.COUNT }.flatMap { t -> values(t).map { Shown.Count(t, it) } } +
            personTopics.flatMap { t -> values(t).flatMap { v -> people.map { Shown.Look(t, v, it) } } } +
            Topic.entries
                .filter { it.kind == TopicKind.SCENE && it != Topic.HEURE && it != Topic.MOMENT && it != Topic.METEO }
                .flatMap { t -> values(t).map { Shown.Thing(t, it) } }

    private fun claims(): List<Line.Claim> =
        placeTopics.flatMap { t -> values(t).flatMap { v -> (0..1).map { Line.Claim(Statement(About.Place(t), v), it) } } } +
            personTopics.flatMap { t ->
                values(t).flatMap { v ->
                    people.flatMap { who ->
                        (0..1).flatMap { variant ->
                            listOf(About.Own(t, who), About.Other(t, who)).map { Line.Claim(Statement(it, v), variant) }
                        }
                    }
                }
            }

    /** Toutes les lignes que le jeu peut dire. */
    private fun lines(): List<Line> {
        val about = abouts()
        val shown = shown()
        val who = people
        return claims() + Line.NeedDetail + Line.Passerby +
            who.map { Line.NothingOn(it) } +
            shown.map { Line.Unmentioned(it) } +
            shown.map { Line.Found(it) } +
            shown.flatMap { s -> sample.map { Line.Confirmed(s, it) } } +
            who.map { Line.Cleared(it, null) } +
            about.flatMap { a -> sample.map { Line.Cleared(it, a) } } +
            shown.flatMap { s -> sample.map { Line.Solved(it, s) } } +
            (1..3).flatMap { n -> about.windowed(n).take(20).map { w -> Line.Method(w.mapIndexed { i, a -> sample[i] to a }) } } +
            Zone.entries.map { Line.Area(it) } +
            shown.flatMap { s -> about.map { Line.Compare(s, it) } }
    }

    /** Personnes citées par une ligne : chacune doit apparaître dans le texte. */
    private fun cited(line: Line): List<Who> =
        when (line) {
            is Line.Claim -> listOfNotNull((line.statement.about as? About.Other)?.who)
            is Line.NothingOn -> listOf(line.who)
            is Line.Confirmed -> listOf(line.by) + cited(line.shown)
            is Line.Cleared -> listOf(line.who) + listOfNotNull((line.unrelated as? About.Other)?.who)
            is Line.Solved -> listOf(line.liar) + cited(line.proof)
            is Line.Method -> line.parts.flatMap { (w, a) -> listOfNotNull(w, (a as? About.Other)?.who) }
            is Line.Compare -> cited(line.shown) + listOfNotNull((line.about as? About.Other)?.who)
            is Line.Found -> cited(line.shown)
            is Line.Unmentioned -> cited(line.shown)
            else -> emptyList()
        }

    private fun cited(shown: Shown): List<Who> = listOfNotNull((shown as? Shown.Look)?.who)

    private val latin = Regex("[A-Za-zÀ-ÿ]")
    private val ends = ".!?。？।۔؟"

    private fun check(
        language: AppLanguage,
        lexicon: Lexicon,
        line: Line,
    ) {
        val text =
            try {
                lexicon.render(line)
            } catch (e: NoSuchElementException) {
                fail("$language : texte manquant pour $line (${e.message})")
            } catch (e: IndexOutOfBoundsException) {
                fail("$language : valeur manquante pour $line (${e.message})")
            }
        val where = "$language, $line : « $text »"
        assertTrue(text.isNotBlank() && text == text.trim(), where)
        assertTrue(listOf("[", "]", "%", "|", "  ", "..").none { it in text }, where)
        assertTrue(text.last() in ends, where)
        for (who in cited(line)) assertTrue(lexicon.name(who) in text || lexicon.genitive(who) in text, "$where : ${who.name} absent")
        if (!language.usesLatinScript) assertTrue(!latin.containsMatchIn(text), "$where : mot latin")
    }

    @Test
    fun `chaque langue dit chaque phrase du jeu`() {
        val all = lines()
        for (language in AppLanguage.entries) {
            val lexicon = Lexicons.of(language)
            all.forEach { check(language, lexicon, it) }
        }
    }

    @Test
    fun `les deux tournures d'une phrase different`() {
        for (language in AppLanguage.entries) {
            val lexicon = Lexicons.of(language)
            claims().filter { it.variant == 0 }.forEach { c ->
                assertNotEquals(lexicon.render(c), lexicon.render(c.copy(variant = 1)), "$language : $c")
            }
        }
    }

    @Test
    fun `les valeurs d'un sujet se disent differemment`() {
        for (language in AppLanguage.entries) {
            val lexicon = Lexicons.of(language)
            for (s in shown()) {
                val same = shown().filter { it != s && lexicon.shown(it) == lexicon.shown(s) }
                assertTrue(same.isEmpty(), "$language : $s et $same se disent pareil")
            }
        }
    }

    @Test
    fun `les accords suivent le genre`() {
        val fr = Lexicons.of(AppLanguage.FRENCH)
        val wet = Statement(About.Own(Topic.MOUILLE, Who("Awa", Gender.F)), 1)
        assertEquals("J’étais trempée jusqu’aux os.", fr.claim(wet, 0))
        assertEquals("Я промокла до нитки.", Lexicons.of(AppLanguage.RUSSIAN).claim(wet, 0))
        assertEquals("Estaba empapada hasta los huesos.", Lexicons.of(AppLanguage.SPANISH).claim(wet, 0))
        assertEquals("كنت مبتلّة حتى العظم.", Lexicons.of(AppLanguage.ARABIC).claim(wet, 0))
        val him = Statement(About.Other(Topic.MOUILLE, Who("Kofi", Gender.M)), 1)
        assertEquals("Кофи промок насквозь.", Lexicons.of(AppLanguage.RUSSIAN).claim(him, 0))
        assertEquals("कोफ़ी पूरी तरह भीगा हुआ था।", Lexicons.of(AppLanguage.HINDI).claim(him, 0))
    }

    @Test
    fun `nombres et heures au format de chaque langue`() {
        val hens = { language: AppLanguage, n: Int -> Lexicons.of(language).shown(Shown.Count(Topic.POULETS, n)) }
        assertEquals("В клетке одна курица.", hens(AppLanguage.RUSSIAN, 1))
        assertEquals("В клетке три курицы.", hens(AppLanguage.RUSSIAN, 3))
        assertEquals("В клетке пять кур.", hens(AppLanguage.RUSSIAN, 5))
        assertEquals("في القفص دجاجتان.", hens(AppLanguage.ARABIC, 2))
        assertEquals("في القفص ثلاث دجاجات.", hens(AppLanguage.ARABIC, 3))
        assertEquals("笼子里有三只鸡。", hens(AppLanguage.MANDARIN, 3))
        assertEquals("The basin holds three fish.", Lexicons.of(AppLanguage.ENGLISH).shown(Shown.Count(Topic.POISSONS, 3)))
        assertEquals("El reloj marca la una.", Lexicons.of(AppLanguage.SPANISH).shown(Shown.Time(1)))
        assertEquals("El reloj marca las tres.", Lexicons.of(AppLanguage.SPANISH).shown(Shown.Time(3)))
        assertEquals("الساعة تشير إلى الحادية عشرة.", Lexicons.of(AppLanguage.ARABIC).shown(Shown.Time(11)))
        assertEquals("Всё случилось около трёх.", Lexicons.of(AppLanguage.RUSSIAN).claim(Statement(About.Place(Topic.HEURE), 3), 1))
    }

    @Test
    fun `les prenoms se citent dans chaque ecriture et se declinent`() {
        val awa = Who("Awa", Gender.F)
        val ru = Lexicons.of(AppLanguage.RUSSIAN)
        assertEquals("У Авы пустые руки.", ru.shown(Shown.Look(Topic.MAINS, 0, awa)))
        assertEquals("আওয়ার হাত খালি।", Lexicons.of(AppLanguage.BENGALI).shown(Shown.Look(Topic.MAINS, 0, awa)))
        assertEquals("Awa’s hands are empty.", Lexicons.of(AppLanguage.ENGLISH).shown(Shown.Look(Topic.MAINS, 0, awa)))
        for (language in AppLanguage.entries.filter { !it.usesLatinScript }) {
            val lexicon = Lexicons.of(language)
            people.forEach { assertTrue(!latin.containsMatchIn(lexicon.name(it)), "$language : ${it.name} non translittéré") }
            assertEquals(people.size, people.map { lexicon.name(it) }.distinct().size, "$language : deux prénoms pareils")
        }
    }

    @Test
    fun `les badges distinguent toujours les temoins`() {
        for (language in AppLanguage.entries) {
            val lexicon = Lexicons.of(language)
            for (a in people) {
                for (b in people) {
                    if (a.name.first() == b.name.first()) continue
                    val badges = lexicon.initials(listOf(a, b))
                    assertNotEquals(badges[0], badges[1], "$language : ${a.name} / ${b.name}")
                    badges.forEachIndexed { i, badge -> assertTrue(lexicon.name(listOf(a, b)[i]).startsWith(badge), "$language : $badge") }
                }
            }
        }
        assertEquals(listOf("Ко", "Ку"), Lexicons.of(AppLanguage.RUSSIAN).initials(listOf(Who("Kofi", Gender.M), Who("Coumba", Gender.F))))
        assertEquals(listOf("A", "K"), Lexicons.of(AppLanguage.FRENCH).initials(listOf(Who("Awa", Gender.F), Who("Kofi", Gender.M))))
    }

    @Test
    fun `toute la campagne se lit dans chaque langue - et la langue ne change pas la reponse`() {
        val cases = (1..Campaign.LEVELS).map { Campaign.level(it) }
        val answers = cases.map { Verifier.solve(it) }
        for (language in AppLanguage.entries) {
            val lexicon = Lexicons.of(language)
            for (case in cases) {
                val s = checkNotNull(Verifier.solve(case))
                val texts =
                    case.witnesses.indices.map { Explain.claim(case, it) } +
                        Explain.method(case) + Explain.solved(case, s.liar, s.key) + Explain.compare(case, s.key) +
                        case.items.indices.map { Explain.describe(case, it) }
                texts.forEach { check(language, lexicon, it) }
            }
        }
        assertEquals(answers, cases.map { Verifier.solve(it) })
    }
}
