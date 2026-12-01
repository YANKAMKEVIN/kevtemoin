package dev.kevin.kevtemoin.domain.text

import dev.kevin.kevtemoin.domain.model.Topic

/**
 * Tables des phrases : pour chaque sujet, une ligne par valeur (0, 1…), deux tournures par ligne.
 * Modèles à remplir par [Phrases.fill].
 */
internal object Texts {
    private fun row(
        a: String,
        b: String,
    ) = listOf(a, b)

    /** Ce que dit un témoin du lieu. */
    val SCENE: Map<Topic, List<List<String>>> =
        mapOf(
            Topic.MOMENT to
                listOf(
                    row("Il faisait encore grand jour.", "C’était en plein jour, on y voyait très bien."),
                    row("Il faisait déjà nuit noire.", "La nuit était tombée depuis un moment."),
                ),
            Topic.METEO to
                listOf(
                    row("Pas une goutte de pluie, tout était sec.", "Il faisait un temps bien sec."),
                    row("Il pleuvait des cordes.", "La pluie tombait fort, je m’en souviens."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    row("La boutique était encore ouverte.", "Le boutiquier n’avait pas encore fermé."),
                    row("La boutique avait déjà baissé son rideau.", "Le rideau de la boutique était fermé."),
                ),
            Topic.VITRE to
                listOf(
                    row("La vitre était intacte, pas une fêlure.", "Personne n’avait touché à la vitre."),
                    row("La vitre était déjà cassée.", "Il y avait un trou dans la vitre."),
                ),
            Topic.LAMPE to
                listOf(
                    row("La lampe était éteinte.", "La lampe ne brillait pas."),
                    row("La lampe était allumée.", "La lampe éclairait tout le coin."),
                ),
            Topic.THE to
                listOf(
                    row("Personne n’avait encore servi le thé.", "Les verres de thé étaient vides."),
                    row("Le thé venait d’être servi, tout chaud.", "Les verres de thé fumaient encore."),
                ),
            Topic.MOTO to
                listOf(
                    row("Aucune moto dans les parages.", "Il n’y avait pas une seule moto."),
                    row("Une moto était là, juste devant.", "J’ai vu une moto devant."),
                ),
            Topic.CHEVRE to
                listOf(
                    row("Pas la moindre chèvre dans le coin.", "Aucune chèvre ne traînait par là."),
                    row("Une chèvre traînait par là.", "Il y avait une chèvre, je l’ai vue."),
                ),
        )

    /** Ce que dit un témoin de lui-même (accords au genre de qui parle). */
    val SELF: Map<Topic, List<List<String>>> =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    row("Je ne portais rien sur la tête.", "J’étais tête nue."),
                    row("J’avais mon chapeau sur la tête.", "Je portais mon chapeau, comme toujours."),
                ),
            Topic.LUNETTES to
                listOf(
                    row("J’avais oublié mes lunettes.", "Je ne portais pas de lunettes."),
                    row("J’avais mes lunettes, j’ai tout vu.", "Mes lunettes sur le nez, je voyais tout."),
                ),
            Topic.MAINS to
                listOf(
                    row("J’avais les mains vides.", "Je ne tenais rien dans les mains."),
                    row("Je tenais un panier, c’est tout.", "J’avais mon panier à la main."),
                    row("J’avais un sac à la main.", "Je portais mon sac, rien d’autre."),
                    row("J’avais mon téléphone à la main.", "Je tenais mon téléphone."),
                ),
            Topic.BANDAGE to
                listOf(
                    row("Je n’avais aucun pansement.", "Mes deux mains allaient très bien."),
                    row("J’avais la main bandée.", "Je m’étais [blessé|blessée] à la main la veille."),
                ),
            Topic.MOUILLE to
                listOf(
                    row("J’étais [resté|restée] bien au sec.", "Je n’avais pas une goutte sur moi."),
                    row("J’étais [trempé|trempée] jusqu’aux os.", "J’étais [tout mouillé|toute mouillée]."),
                ),
        )

    /** Ce que dit un témoin d'un autre témoin (accords au genre de celui dont on parle). */
    val OTHER: Map<Topic, List<List<String>>> =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    row("%n était tête nue.", "%n ne portait rien sur la tête."),
                    row("%n portait un chapeau.", "%n avait un chapeau sur la tête."),
                ),
            Topic.LUNETTES to
                listOf(
                    row("%n n’avait pas de lunettes.", "%n ne portait pas de lunettes."),
                    row("%n portait ses lunettes.", "%n avait ses lunettes sur le nez."),
                ),
            Topic.MAINS to
                listOf(
                    row("%n avait les mains vides.", "%n ne tenait rien."),
                    row("%n tenait un panier.", "%n avait un panier à la main."),
                    row("%n avait un sac à la main.", "%n portait un sac."),
                    row("%n avait son téléphone à la main.", "%n tenait son téléphone."),
                ),
            Topic.BANDAGE to
                listOf(
                    row("%n n’avait aucun pansement.", "Les mains %de allaient très bien."),
                    row("%n avait la main bandée.", "%n avait un pansement à la main."),
                ),
            Topic.MOUILLE to
                listOf(
                    row("%n était [resté|restée] au sec.", "%n n’avait pas une goutte sur [lui|elle]."),
                    row("%n était [trempé|trempée].", "%n était [tout mouillé|toute mouillée]."),
                ),
        )

    /** Ce que montre la photo d'une personne (présent de constat). */
    val SHOWN_PERSON: Map<Topic, List<String>> =
        mapOf(
            Topic.CHAPEAU to listOf("%n est tête nue.", "%n porte un chapeau."),
            Topic.LUNETTES to listOf("%n ne porte pas de lunettes.", "%n porte des lunettes."),
            Topic.MAINS to listOf("%n a les mains vides.", "%n tient un panier.", "%n tient un sac.", "%n tient un téléphone."),
            Topic.BANDAGE to listOf("%n n’a aucun pansement.", "%n a la main bandée."),
            Topic.MOUILLE to listOf("%n est [sec|sèche].", "%n est [trempé|trempée]."),
        )

    /** Ce que montre la photo d'un objet. */
    val SHOWN_SCENE: Map<Topic, List<String>> =
        mapOf(
            Topic.BOUTIQUE to listOf("La boutique est ouverte.", "La boutique a baissé son rideau."),
            Topic.VITRE to listOf("La vitre est intacte.", "La vitre est cassée."),
            Topic.LAMPE to listOf("La lampe est éteinte.", "La lampe est allumée."),
            Topic.THE to listOf("Les verres de thé sont vides.", "Les verres de thé fument."),
            Topic.MOTO to listOf("Pas de moto ici.", "Une moto est là."),
            Topic.CHEVRE to listOf("Pas de chèvre ici.", "Une chèvre est là."),
        )

    /** De quoi parle une phrase (« Awa parle de l’heure »). Pour une personne : « %de » ou « sa / ses ». */
    val SUBJECT: Map<Topic, String> =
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

    val SUBJECT_SELF: Map<Topic, String> =
        mapOf(
            Topic.CHAPEAU to "de son chapeau",
            Topic.LUNETTES to "de ses lunettes",
            Topic.MAINS to "de ce qu’[il|elle] tenait",
            Topic.BANDAGE to "de son pansement",
            Topic.MOUILLE to "de ses habits",
        )

    val SUBJECT_OTHER: Map<Topic, String> =
        mapOf(
            Topic.CHAPEAU to "du chapeau %de",
            Topic.LUNETTES to "des lunettes %de",
            Topic.MAINS to "des mains %de",
            Topic.BANDAGE to "du pansement %de",
            Topic.MOUILLE to "des habits %de",
        )
}
