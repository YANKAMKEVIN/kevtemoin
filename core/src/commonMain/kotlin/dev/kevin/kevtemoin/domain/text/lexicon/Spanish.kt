package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/** L'espagnol : accords au genre (« mojado », « mojada »), « la una » mais « las tres ». */
internal object Spanish : Lexicon() {
    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("Todavía era pleno día.", "Era de día, se veía perfectamente."),
                    listOf("Ya era noche cerrada.", "Hacía rato que había anochecido."),
                ),
            Topic.METEO to
                listOf(
                    listOf("Ni una gota de lluvia, todo estaba seco.", "Hacía un tiempo bien seco."),
                    listOf("Llovía a cántaros.", "Llovía fuerte, me acuerdo bien."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("La tienda todavía estaba abierta.", "El tendero aún no había cerrado."),
                    listOf("La tienda ya había bajado la persiana.", "La persiana de la tienda estaba bajada."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("El cristal estaba intacto, ni una grieta.", "Nadie había tocado el cristal."),
                    listOf("El cristal ya estaba roto.", "Había un agujero en el cristal."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("La lámpara estaba apagada.", "La lámpara no alumbraba."),
                    listOf("La lámpara estaba encendida.", "La lámpara iluminaba toda la esquina."),
                ),
            Topic.THE to
                listOf(
                    listOf("Nadie había servido el té todavía.", "Los vasos de té estaban vacíos."),
                    listOf("Acababan de servir el té, bien caliente.", "Los vasos de té aún humeaban."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("Ninguna moto por los alrededores.", "No había ni una sola moto."),
                    listOf("Había una moto, justo delante.", "Vi una moto delante."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("Ni una cabra por la zona.", "No andaba ninguna cabra por ahí."),
                    listOf("Una cabra andaba por ahí.", "Había una cabra, la vi."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("No llevaba nada en la cabeza.", "Iba con la cabeza descubierta."),
                    listOf("Llevaba mi sombrero puesto.", "Llevaba mi sombrero, como siempre."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("Se me habían olvidado las gafas.", "No llevaba gafas."),
                    listOf("Llevaba mis gafas, lo vi todo.", "Con mis gafas puestas, lo veía todo."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("Tenía las manos vacías.", "No llevaba nada en las manos."),
                    listOf("Llevaba una cesta, nada más.", "Tenía mi cesta en la mano."),
                    listOf("Tenía un bolso en la mano.", "Llevaba mi bolso, nada más."),
                    listOf("Tenía el móvil en la mano.", "Sostenía mi móvil."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("No llevaba ninguna venda.", "Tenía las dos manos perfectamente."),
                    listOf("Tenía la mano vendada.", "Me había hecho daño en la mano el día antes."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("Me había quedado bien [seco|seca].", "No tenía ni una gota encima."),
                    listOf("Estaba [empapado|empapada] hasta los huesos.", "Estaba [todo mojado|toda mojada]."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n iba con la cabeza descubierta.", "%n no llevaba nada en la cabeza."),
                    listOf("%n llevaba un sombrero.", "%n tenía un sombrero en la cabeza."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n no tenía gafas.", "%n no llevaba gafas."),
                    listOf("%n llevaba sus gafas.", "%n tenía las gafas puestas."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n tenía las manos vacías.", "%n no llevaba nada."),
                    listOf("%n llevaba una cesta.", "%n tenía una cesta en la mano."),
                    listOf("%n tenía un bolso en la mano.", "%n llevaba un bolso."),
                    listOf("%n tenía el móvil en la mano.", "%n sostenía su móvil."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n no llevaba ninguna venda.", "Las manos de %n estaban perfectamente."),
                    listOf("%n tenía la mano vendada.", "%n llevaba una venda en la mano."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n se había quedado [seco|seca].", "%n no tenía ni una gota encima."),
                    listOf("%n estaba [empapado|empapada].", "%n estaba [todo mojado|toda mojada]."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n va con la cabeza descubierta.", "%n lleva un sombrero."),
            Topic.LUNETTES to listOf("%n no lleva gafas.", "%n lleva gafas."),
            Topic.MAINS to listOf("%n tiene las manos vacías.", "%n lleva una cesta.", "%n lleva un bolso.", "%n tiene un móvil."),
            Topic.BANDAGE to listOf("%n no lleva ninguna venda.", "%n tiene la mano vendada."),
            Topic.MOUILLE to listOf("%n está [seco|seca].", "%n está [empapado|empapada]."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("La tienda está abierta.", "La tienda tiene la persiana bajada."),
            Topic.VITRE to listOf("El cristal está intacto.", "El cristal está roto."),
            Topic.LAMPE to listOf("La lámpara está apagada.", "La lámpara está encendida."),
            Topic.THE to listOf("Los vasos de té están vacíos.", "Los vasos de té humean."),
            Topic.MOTO to listOf("Aquí no hay ninguna moto.", "Aquí hay una moto."),
            Topic.CHEVRE to listOf("Aquí no hay ninguna cabra.", "Aquí hay una cabra."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "de la hora",
            Topic.MOMENT to "de la luz del día",
            Topic.METEO to "del tiempo que hacía",
            Topic.BOUTIQUE to "de la tienda",
            Topic.VITRE to "del cristal",
            Topic.LAMPE to "de la lámpara",
            Topic.THE to "del té",
            Topic.POULETS to "de los pollos",
            Topic.POISSONS to "de los peces",
            Topic.BALLONS to "de los globos",
            Topic.MOTO to "de las motos",
            Topic.CHEVRE to "de las cabras",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "de su sombrero",
            Topic.LUNETTES to "de sus gafas",
            Topic.MAINS to "de lo que llevaba en las manos",
            Topic.BANDAGE to "de su venda",
            Topic.MOUILLE to "de su ropa",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "del sombrero de %n",
            Topic.LUNETTES to "de las gafas de %n",
            Topic.MAINS to "de las manos de %n",
            Topic.BANDAGE to "de la venda de %n",
            Topic.MOUILLE to "de la ropa de %n",
        )

    override val areas =
        mapOf(
            Zone.SKY to "Mira hacia el cielo: ahí hay un detalle que desmiente a un testigo.",
            Zone.WALL to "Mira hacia las fachadas: ahí hay un detalle que desmiente a un testigo.",
            Zone.PERSON to "Mira hacia la gente: ahí hay un detalle que desmiente a un testigo.",
            Zone.GROUND to "Mira hacia el suelo: ahí hay un detalle que desmiente a un testigo.",
        )

    override val needDetail = "Primero, una prueba: toca en la foto el detalle que no encaja."
    override val passerby = "Alguien del barrio que pasaba: no es testigo."
    override val nothingOn = "Nada en el aspecto de %n desmiente una frase."
    override val unmentioned = "Ningún testigo habla de eso."
    override val found = "Eso no encaja con una de las frases: ¿quién miente?"
    override val confirmed = "Tal como dijo %n: aquí no hay nada raro."
    override val cleared = "%n decía la verdad: este detalle le da la razón. Vuelve a leer las otras frases."
    override val clearedUnrelated = "%n decía la verdad: este detalle no dice nada %a. Vuelve a leer las otras frases."
    override val solved = "%n mintió."
    override val compare = "¿Quién habló %a?"

    private val HOURS =
        listOf(
            "",
            "la una",
            "las dos",
            "las tres",
            "las cuatro",
            "las cinco",
            "las seis",
            "las siete",
            "las ocho",
            "las nueve",
            "las diez",
            "las once",
            "las doce",
        )

    override fun saysHour(
        hour: Int,
        variant: Int,
    ): String {
        val verb = if (hour == 1) "Era" else "Eran"
        return if (variant == 0) "$verb ${HOURS[hour]} en punto, miré la hora." else "Todo pasó hacia ${HOURS[hour]}."
    }

    private val NUMBERS = listOf("", "", "dos", "tres", "cuatro", "cinco", "seis", "siete")

    private fun amount(
        topic: Topic,
        n: Int,
    ): String =
        when (topic) {
            Topic.POULETS -> if (n == 1) "un solo pollo" else "${NUMBERS[n]} pollos"
            Topic.POISSONS -> if (n == 1) "un solo pez" else "${NUMBERS[n]} peces"
            else -> if (n == 1) "un solo globo" else "${NUMBERS[n]} globos"
        }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        val left = if (n == 1) "Quedaba" else "Quedaban"
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "$left $it en la jaula." else "Conté $it en la jaula."
            Topic.POISSONS -> if (variant == 0) "Había $it en el barreño." else "Vi $it en el barreño."
            else -> if (variant == 0) "Había $it en la pared." else "Conté $it en la pared."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "El cielo: ${if (night) "noche cerrada" else "pleno día"}, ${if (rain) "bajo la lluvia" else "tiempo seco"}."

    override fun clock(hour: Int) = "El reloj marca ${HOURS[hour]}."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> "En la jaula hay $it."
            Topic.POISSONS -> "En el barreño hay $it."
            else -> "En la pared hay $it."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) {
            return fill("%n habla %a: busca en la foto lo que [lo|la] desmiente.", parts[0].first, parts[0].second)
        }
        val said = parts.mapIndexed { i, (who, about) -> "${name(who)} ${if (i == 0) "habla " else ""}$about" }
        // « y » devient « e » devant un son « i » : « y Kofi », « e Ibrahim ».
        val and = if (name(parts.last().first).startsWith("I")) "e" else "y"
        return "${said.dropLast(1).joinToString(", ")} $and ${said.last()}: comprueba cada frase en la foto."
    }
}
