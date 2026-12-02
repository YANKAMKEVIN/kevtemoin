package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.TopicKind
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.About
import dev.kevin.kevtemoin.domain.text.Line
import dev.kevin.kevtemoin.domain.text.Shown
import dev.kevin.kevtemoin.domain.text.Statement
import dev.kevin.kevtemoin.domain.text.Who

/**
 * Les mots d'une langue : chaque phrase y est écrite entière, cas par cas (valeur, tournure, genre),
 * pour que la grammaire reste juste partout. Les modèles connaissent quatre marques :
 *  - « [m|f] » : forme au masculin ou au féminin selon la personne concernée ;
 *  - « %n » : son prénom ; « %g » : son prénom après « de » (décliné en russe, élidé en français…) ;
 *  - « %a » : le sujet dont on parle (voir [about]).
 *
 * Les heures et les quantités ont leurs fonctions, car chaque langue a ses accords de nombre.
 */
abstract class Lexicon {
    /** Prénoms affichés, par prénom d'origine (absents : inchangés). */
    protected open val names: Map<String, String> = emptyMap()

    /** Prénoms après « de » quand la langue les décline (absents : comme [names]). */
    protected open val genitives: Map<String, String> = emptyMap()

    /** Ce qui sépare deux phrases (rien en chinois). */
    protected open val gap: String = " "

    /** Le lieu : [sujet][valeur][tournure]. */
    internal abstract val place: Map<Topic, List<List<String>>>

    /** Ce qu'un témoin dit de lui-même : [sujet][valeur][tournure], accordé à son genre. */
    internal abstract val own: Map<Topic, List<List<String>>>

    /** Ce qu'un témoin dit d'un autre : [sujet][valeur][tournure], avec « %n » ou « %g ». */
    internal abstract val other: Map<Topic, List<List<String>>>

    /** Ce que montre la photo d'une personne : [sujet][valeur]. */
    internal abstract val looks: Map<Topic, List<String>>

    /** Ce que montre la photo d'un objet : [sujet][valeur]. */
    internal abstract val things: Map<Topic, List<String>>

    /** Sujets du lieu (« de l’heure »), de soi (« de son chapeau »), d'un autre (« du chapeau d’Awa »). */
    internal abstract val aboutPlace: Map<Topic, String>
    internal abstract val aboutOwn: Map<Topic, String>
    internal abstract val aboutOther: Map<Topic, String>

    /** Zones de la photo, dans l'indice de la loupe : phrase entière. */
    internal abstract val areas: Map<Zone, String>

    internal abstract val needDetail: String
    internal abstract val passerby: String

    /** « Rien chez %n ne dément une phrase. » */
    internal abstract val nothingOn: String

    /** Suit ce que montre le détail. */
    internal abstract val unmentioned: String
    internal abstract val found: String

    /** « Comme l’a dit %n : rien ne cloche ici. » */
    internal abstract val confirmed: String

    /** « %n disait vrai : ce détail [lui] donne raison… » */
    internal abstract val cleared: String

    /** « %n disait vrai : ce détail ne dit rien %a… » */
    internal abstract val clearedUnrelated: String

    /** « %n a menti. », suivi de la preuve. */
    internal abstract val solved: String

    /** « Qui a parlé %a ? », après ce que montre le détail. */
    internal abstract val compare: String

    /** Un témoin affirme l'heure [hour] (1..12). */
    internal abstract fun saysHour(
        hour: Int,
        variant: Int,
    ): String

    /** Un témoin affirme une quantité [n] (1..5) de poulets, poissons ou ballons. */
    internal abstract fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String

    internal abstract fun sky(
        night: Boolean,
        rain: Boolean,
    ): String

    internal abstract fun clock(hour: Int): String

    internal abstract fun count(
        topic: Topic,
        n: Int,
    ): String

    /** Indice 1 : chaque témoin et le sujet de sa phrase (déjà mis en mots). */
    internal abstract fun method(parts: List<Pair<Who, String>>): String

    /** Prénom affiché. */
    fun name(who: Who): String = names[who.name] ?: who.name

    /** Prénom après « de ». */
    internal open fun genitive(who: Who): String = genitives[who.name] ?: name(who)

    /** Met en mots une ligne du jeu. */
    fun render(line: Line): String =
        when (line) {
            is Line.Claim -> claim(line.statement, line.variant)
            Line.NeedDetail -> needDetail
            Line.Passerby -> passerby
            is Line.NothingOn -> fill(nothingOn, line.who)
            is Line.Unmentioned -> shown(line.shown) + gap + unmentioned
            is Line.Found -> shown(line.shown) + gap + found
            is Line.Confirmed -> shown(line.shown) + gap + fill(confirmed, line.by)
            is Line.Cleared ->
                line.unrelated?.let { fill(clearedUnrelated, line.who, about(it)) } ?: fill(cleared, line.who)
            is Line.Solved -> fill(solved, line.liar) + gap + shown(line.proof)
            is Line.Method -> method(line.parts.map { (who, about) -> who to about(about) })
            is Line.Area -> areas.getValue(line.zone)
            is Line.Compare -> shown(line.shown) + gap + fill(compare, null, about(line.about))
        }

    /** La phrase d'un témoin. */
    fun claim(
        s: Statement,
        variant: Int,
    ): String {
        val v = variant.coerceIn(0, 1)
        return when (val a = s.about) {
            is About.Place ->
                when {
                    a.topic == Topic.HEURE -> saysHour(s.value, v)
                    a.topic.kind == TopicKind.COUNT -> saysCount(a.topic, s.value, v)
                    else -> place.getValue(a.topic)[s.value][v]
                }
            is About.Own -> fill(own.getValue(a.topic)[s.value][v], a.speaker)
            is About.Other -> fill(other.getValue(a.topic)[s.value][v], a.who)
        }
    }

    /** Ce que montre un détail. */
    fun shown(s: Shown): String =
        when (s) {
            is Shown.Weather -> sky(s.night, s.rain)
            is Shown.Time -> clock(s.hour)
            is Shown.Count -> count(s.topic, s.n)
            is Shown.Look -> fill(looks.getValue(s.topic)[s.value], s.who)
            is Shown.Thing -> things.getValue(s.topic)[s.value]
        }

    /** Le sujet d'une phrase, tel qu'on le cite après « parler ». */
    fun about(a: About): String =
        when (a) {
            is About.Place -> aboutPlace.getValue(a.topic)
            is About.Own -> fill(aboutOwn.getValue(a.topic), a.speaker)
            is About.Other -> fill(aboutOther.getValue(a.topic), a.who)
        }

    /**
     * Ce qu'on écrit sur le badge de chaque témoin : la première lettre de son prénom affiché, ou
     * davantage si deux prénoms commencent pareil dans cette écriture (le badge doit les distinguer).
     */
    fun initials(witnesses: List<Who>): List<String> {
        val shown = witnesses.map { name(it) }
        return shown.map { mine ->
            var length = 1
            while (length < mine.length && shown.any { it != mine && prefix(it, length) == prefix(mine, length) }) length++
            prefix(mine, length)
        }
    }

    /** Les [length] premières lettres, sans couper une lettre de ses signes (voyelles, virama…). */
    private fun prefix(
        s: String,
        length: Int,
    ): String {
        var end = length.coerceAtMost(s.length)
        while (end < s.length && s[end].category in MARKS) end++
        return s.substring(0, end)
    }

    /** Remplit un modèle pour la personne [who] (accords, prénom) et le sujet [about]. */
    protected fun fill(
        template: String,
        who: Who?,
        about: String = "",
    ): String {
        val agreed = AGREEMENT.replace(template) { if (who?.gender == Gender.F) it.groupValues[2] else it.groupValues[1] }
        return agreed
            .replace("%a", about)
            .replace("%g", who?.let { genitive(it) } ?: "")
            .replace("%n", who?.let { name(it) } ?: "")
    }

    private companion object {
        val AGREEMENT = Regex("""\[([^|\]]*)\|([^\]]*)\]""")
        val MARKS = setOf(CharCategory.NON_SPACING_MARK, CharCategory.COMBINING_SPACING_MARK, CharCategory.ENCLOSING_MARK)
    }
}
