package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/** Le français, langue d'origine du jeu. « %g » y devient « de Kofi » ou « d’Awa ». */
internal object French : Lexicon() {
    override fun genitive(who: Who): String = de(name(who))

    /** « de Kofi », « d’Awa », « d’Habiba ». */
    fun de(name: String): String = if (name.firstOrNull()?.uppercaseChar()?.let { it in VOWELS } == true) "d’$name" else "de $name"

    private const val VOWELS = "AEIOUÉÈÊÂÎÏÔH"

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("Il faisait encore grand jour.", "C’était en plein jour, on y voyait très bien."),
                    listOf("Il faisait déjà nuit noire.", "La nuit était tombée depuis un moment."),
                ),
            Topic.METEO to
                listOf(
                    listOf("Pas une goutte de pluie, tout était sec.", "Il faisait un temps bien sec."),
                    listOf("Il pleuvait des cordes.", "La pluie tombait fort, je m’en souviens."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("La boutique était encore ouverte.", "Le boutiquier n’avait pas encore fermé."),
                    listOf("La boutique avait déjà baissé son rideau.", "Le rideau de la boutique était fermé."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("La vitre était intacte, pas une fêlure.", "Personne n’avait touché à la vitre."),
                    listOf("La vitre était déjà cassée.", "Il y avait un trou dans la vitre."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("La lampe était éteinte.", "La lampe ne brillait pas."),
                    listOf("La lampe était allumée.", "La lampe éclairait tout le coin."),
                ),
            Topic.THE to
                listOf(
                    listOf("Personne n’avait encore servi le thé.", "Les verres de thé étaient vides."),
                    listOf("Le thé venait d’être servi, tout chaud.", "Les verres de thé fumaient encore."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("Aucune moto dans les parages.", "Il n’y avait pas une seule moto."),
                    listOf("Une moto était là, juste devant.", "J’ai vu une moto devant."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("Pas la moindre chèvre dans le coin.", "Aucune chèvre ne traînait par là."),
                    listOf("Une chèvre traînait par là.", "Il y avait une chèvre, je l’ai vue."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("Je ne portais rien sur la tête.", "J’étais tête nue."),
                    listOf("J’avais mon chapeau sur la tête.", "Je portais mon chapeau, comme toujours."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("J’avais oublié mes lunettes.", "Je ne portais pas de lunettes."),
                    listOf("J’avais mes lunettes, j’ai tout vu.", "Mes lunettes sur le nez, je voyais tout."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("J’avais les mains vides.", "Je ne tenais rien dans les mains."),
                    listOf("Je tenais un panier, c’est tout.", "J’avais mon panier à la main."),
                    listOf("J’avais un sac à la main.", "Je portais mon sac, rien d’autre."),
                    listOf("J’avais mon téléphone à la main.", "Je tenais mon téléphone."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("Je n’avais aucun pansement.", "Mes deux mains allaient très bien."),
                    listOf("J’avais la main bandée.", "Je m’étais [blessé|blessée] à la main la veille."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("J’étais [resté|restée] bien au sec.", "Je n’avais pas une goutte sur moi."),
                    listOf("J’étais [trempé|trempée] jusqu’aux os.", "J’étais [tout mouillé|toute mouillée]."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n était tête nue.", "%n ne portait rien sur la tête."),
                    listOf("%n portait un chapeau.", "%n avait un chapeau sur la tête."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n n’avait pas de lunettes.", "%n ne portait pas de lunettes."),
                    listOf("%n portait ses lunettes.", "%n avait ses lunettes sur le nez."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n avait les mains vides.", "%n ne tenait rien."),
                    listOf("%n tenait un panier.", "%n avait un panier à la main."),
                    listOf("%n avait un sac à la main.", "%n portait un sac."),
                    listOf("%n avait son téléphone à la main.", "%n tenait son téléphone."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n n’avait aucun pansement.", "Les mains %g allaient très bien."),
                    listOf("%n avait la main bandée.", "%n avait un pansement à la main."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n était [resté|restée] au sec.", "%n n’avait pas une goutte sur [lui|elle]."),
                    listOf("%n était [trempé|trempée].", "%n était [tout mouillé|toute mouillée]."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n est tête nue.", "%n porte un chapeau."),
            Topic.LUNETTES to listOf("%n ne porte pas de lunettes.", "%n porte des lunettes."),
            Topic.MAINS to listOf("%n a les mains vides.", "%n tient un panier.", "%n tient un sac.", "%n tient un téléphone."),
            Topic.BANDAGE to listOf("%n n’a aucun pansement.", "%n a la main bandée."),
            Topic.MOUILLE to listOf("%n est [sec|sèche].", "%n est [trempé|trempée]."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("La boutique est ouverte.", "La boutique a baissé son rideau."),
            Topic.VITRE to listOf("La vitre est intacte.", "La vitre est cassée."),
            Topic.LAMPE to listOf("La lampe est éteinte.", "La lampe est allumée."),
            Topic.THE to listOf("Les verres de thé sont vides.", "Les verres de thé fument."),
            Topic.MOTO to listOf("Pas de moto ici.", "Une moto est là."),
            Topic.CHEVRE to listOf("Pas de chèvre ici.", "Une chèvre est là."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "de l’heure",
            Topic.MOMENT to "de la lumière du jour",
            Topic.METEO to "du temps qu’il faisait",
            Topic.BOUTIQUE to "de la boutique",
            Topic.VITRE to "de la vitre",
            Topic.LAMPE to "de la lampe",
            Topic.THE to "du thé",
            Topic.POULETS to "des poulets",
            Topic.POISSONS to "des poissons",
            Topic.BALLONS to "des ballons",
            Topic.MOTO to "des motos",
            Topic.CHEVRE to "des chèvres",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "de son chapeau",
            Topic.LUNETTES to "de ses lunettes",
            Topic.MAINS to "de ce qu’[il|elle] tenait",
            Topic.BANDAGE to "de son pansement",
            Topic.MOUILLE to "de ses habits",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "du chapeau %g",
            Topic.LUNETTES to "des lunettes %g",
            Topic.MAINS to "des mains %g",
            Topic.BANDAGE to "du pansement %g",
            Topic.MOUILLE to "des habits %g",
        )

    override val areas =
        mapOf(
            Zone.SKY to "Regarde du côté du ciel : un détail y dément un témoin.",
            Zone.WALL to "Regarde du côté des façades : un détail y dément un témoin.",
            Zone.PERSON to "Regarde du côté des gens : un détail y dément un témoin.",
            Zone.GROUND to "Regarde du côté du sol : un détail y dément un témoin.",
        )

    override val needDetail = "D’abord une preuve : touche sur la photo le détail qui cloche."
    override val passerby = "Un passant du quartier : il ne témoigne pas."
    override val nothingOn = "Rien chez %n ne dément une phrase."
    override val unmentioned = "Aucun témoin n’en parle."
    override val found = "Ça ne colle pas avec une des phrases : qui ment ?"
    override val confirmed = "Comme l’a dit %n : rien ne cloche ici."
    override val cleared = "%n disait vrai : ce détail lui donne raison. Relis les autres phrases."
    override val clearedUnrelated = "%n disait vrai : ce détail ne dit rien %a. Relis les autres phrases."
    override val solved = "%n a menti."
    override val compare = "Qui a parlé %a ?"

    fun hours(h: Int): String = if (h == 1) "1 heure" else "$h heures"

    override fun saysHour(
        hour: Int,
        variant: Int,
    ) = if (variant == 0) "Il était ${hours(hour)} pile, j’ai regardé l’heure." else "Tout s’est passé vers ${hours(hour)}."

    private val NUMBERS = listOf("aucun", "un seul", "deux", "trois", "quatre", "cinq", "six", "sept")
    private val NOUNS = mapOf(Topic.POULETS to "poulet", Topic.POISSONS to "poisson", Topic.BALLONS to "ballon")

    /** « trois poulets », « un seul poulet ». */
    fun count(
        n: Int,
        noun: String,
    ): String = "${NUMBERS.getOrElse(n) { "$n" }} $noun${if (n > 1) "s" else ""}"

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = count(n, NOUNS.getValue(topic))
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "Il restait $it dans la cage." else "J’ai compté $it dans la cage."
            Topic.POISSONS -> if (variant == 0) "Il y avait $it dans la bassine." else "J’ai vu $it dans la bassine."
            else -> if (variant == 0) "Il y avait $it au mur." else "J’ai compté $it au mur."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "Le ciel : ${if (night) "nuit noire" else "plein jour"}, ${if (rain) "sous la pluie" else "temps sec"}."

    override fun clock(hour: Int) = "L’horloge marque ${hours(hour)}."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = count(n, NOUNS.getValue(topic))
        return when (topic) {
            Topic.POULETS -> "La cage contient $it."
            Topic.POISSONS -> "La bassine contient $it."
            else -> "On compte $it au mur."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) return fill("%n parle %a : cherche sur la photo ce qui [le|la] contredit.", parts[0].first, parts[0].second)
        val said = parts.mapIndexed { i, (who, about) -> "${name(who)} ${if (i == 0) "parle " else ""}$about" }
        return "${said.dropLast(1).joinToString(", ")} et ${said.last()} : vérifie chaque phrase sur la photo."
    }
}
