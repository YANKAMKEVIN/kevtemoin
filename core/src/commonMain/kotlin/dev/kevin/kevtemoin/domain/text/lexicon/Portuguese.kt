package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/** Le portugais (du Brésil) : accords au genre (« molhado », « molhada »), « uma hora », « três horas ». */
internal object Portuguese : Lexicon() {
    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("Ainda era dia claro.", "Era pleno dia, dava para ver tudo."),
                    listOf("Já era noite fechada.", "Já tinha anoitecido fazia um tempo."),
                ),
            Topic.METEO to
                listOf(
                    listOf("Nem uma gota de chuva, estava tudo seco.", "O tempo estava bem seco."),
                    listOf("Estava chovendo a cântaros.", "A chuva caía forte, eu me lembro."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("A loja ainda estava aberta.", "O lojista ainda não tinha fechado."),
                    listOf("A loja já tinha baixado a porta.", "A porta de aço da loja estava fechada."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("O vidro estava inteiro, nem uma rachadura.", "Ninguém tinha mexido no vidro."),
                    listOf("O vidro já estava quebrado.", "Tinha um buraco no vidro."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("O lampião estava apagado.", "O lampião não brilhava."),
                    listOf("O lampião estava aceso.", "O lampião iluminava o canto todo."),
                ),
            Topic.THE to
                listOf(
                    listOf("Ninguém tinha servido o chá ainda.", "Os copos de chá estavam vazios."),
                    listOf("O chá tinha acabado de ser servido, bem quente.", "Os copos de chá ainda soltavam vapor."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("Nenhuma moto por perto.", "Não tinha uma moto sequer."),
                    listOf("Tinha uma moto ali, bem na frente.", "Eu vi uma moto na frente."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("Nem sombra de cabra por ali.", "Nenhuma cabra andava por ali."),
                    listOf("Uma cabra andava por ali.", "Tinha uma cabra, eu vi."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("Eu não tinha nada na cabeça.", "Eu estava sem chapéu."),
                    listOf("Eu estava com meu chapéu na cabeça.", "Eu usava meu chapéu, como sempre."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("Eu tinha esquecido os óculos.", "Eu não estava de óculos."),
                    listOf("Eu estava de óculos, vi tudo.", "Com os óculos no rosto, eu via tudo."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("Eu estava de mãos vazias.", "Eu não segurava nada nas mãos."),
                    listOf("Eu segurava uma cesta, só isso.", "Eu estava com minha cesta na mão."),
                    listOf("Eu estava com uma bolsa na mão.", "Eu levava minha bolsa, nada mais."),
                    listOf("Eu estava com o celular na mão.", "Eu segurava meu celular."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("Eu não tinha nenhum curativo.", "Minhas duas mãos estavam ótimas."),
                    listOf("Eu estava com a mão enfaixada.", "Eu tinha machucado a mão na véspera."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("Eu tinha [ficado sequinho|ficado sequinha].", "Não tinha uma gota em mim."),
                    listOf("Eu estava [encharcado|encharcada] até os ossos.", "Eu estava [todo molhado|toda molhada]."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n estava sem chapéu.", "%n não tinha nada na cabeça."),
                    listOf("%n usava um chapéu.", "%n estava de chapéu."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n não tinha óculos.", "%n não estava de óculos."),
                    listOf("%n estava de óculos.", "%n estava com os óculos no rosto."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n estava de mãos vazias.", "%n não segurava nada."),
                    listOf("%n segurava uma cesta.", "%n estava com uma cesta na mão."),
                    listOf("%n estava com uma bolsa na mão.", "%n levava uma bolsa."),
                    listOf("%n estava com o celular na mão.", "%n segurava o celular."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n não tinha nenhum curativo.", "As mãos de %n estavam ótimas."),
                    listOf("%n estava com a mão enfaixada.", "%n tinha um curativo na mão."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n tinha ficado [seco|seca].", "%n não tinha uma gota no corpo."),
                    listOf("%n estava [encharcado|encharcada].", "%n estava [todo molhado|toda molhada]."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n está sem chapéu.", "%n está de chapéu."),
            Topic.LUNETTES to listOf("%n não está de óculos.", "%n está de óculos."),
            Topic.MAINS to listOf("%n está de mãos vazias.", "%n segura uma cesta.", "%n segura uma bolsa.", "%n segura um celular."),
            Topic.BANDAGE to listOf("%n não tem nenhum curativo.", "%n está com a mão enfaixada."),
            Topic.MOUILLE to listOf("%n está [seco|seca].", "%n está [encharcado|encharcada]."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("A loja está aberta.", "A loja está com a porta baixada."),
            Topic.VITRE to listOf("O vidro está inteiro.", "O vidro está quebrado."),
            Topic.LAMPE to listOf("O lampião está apagado.", "O lampião está aceso."),
            Topic.THE to listOf("Os copos de chá estão vazios.", "Os copos de chá soltam vapor."),
            Topic.MOTO to listOf("Nenhuma moto aqui.", "Tem uma moto aqui."),
            Topic.CHEVRE to listOf("Nenhuma cabra aqui.", "Tem uma cabra aqui."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "da hora",
            Topic.MOMENT to "da luz do dia",
            Topic.METEO to "do tempo que fazia",
            Topic.BOUTIQUE to "da loja",
            Topic.VITRE to "do vidro",
            Topic.LAMPE to "do lampião",
            Topic.THE to "do chá",
            Topic.POULETS to "das galinhas",
            Topic.POISSONS to "dos peixes",
            Topic.BALLONS to "dos balões",
            Topic.MOTO to "das motos",
            Topic.CHEVRE to "das cabras",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "do próprio chapéu",
            Topic.LUNETTES to "dos próprios óculos",
            Topic.MAINS to "do que [ele|ela] segurava",
            Topic.BANDAGE to "do próprio curativo",
            Topic.MOUILLE to "das próprias roupas",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "do chapéu de %n",
            Topic.LUNETTES to "dos óculos de %n",
            Topic.MAINS to "das mãos de %n",
            Topic.BANDAGE to "do curativo de %n",
            Topic.MOUILLE to "das roupas de %n",
        )

    override val areas =
        mapOf(
            Zone.SKY to "Olhe para o céu: um detalhe ali desmente uma testemunha.",
            Zone.WALL to "Olhe para as fachadas: um detalhe ali desmente uma testemunha.",
            Zone.PERSON to "Olhe para as pessoas: um detalhe ali desmente uma testemunha.",
            Zone.GROUND to "Olhe para o chão: um detalhe ali desmente uma testemunha.",
        )

    override val needDetail = "Primeiro, uma prova: toque na foto o detalhe que não bate."
    override val passerby = "Alguém do bairro de passagem: não é testemunha."
    override val nothingOn = "Nada na aparência de %n desmente uma frase."
    override val unmentioned = "Nenhuma testemunha fala disso."
    override val found = "Isso não bate com uma das frases: quem está mentindo?"
    override val confirmed = "Como %n disse: nada de errado aqui."
    override val cleared = "%n dizia a verdade: este detalhe dá razão a [ele|ela]. Releia as outras frases."
    override val clearedUnrelated = "%n dizia a verdade: este detalhe não diz nada %a. Releia as outras frases."
    override val solved = "%n mentiu."
    override val compare = "Quem falou %a?"

    private val NUMBERS = listOf("", "uma", "duas", "três", "quatro", "cinco", "seis", "sete", "oito", "nove", "dez", "onze", "doze")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ): String {
        val time = if (hour == 1) "Era uma hora" else "Eram ${NUMBERS[hour]} horas"
        val around = if (hour == 1) "da uma" else "das ${NUMBERS[hour]}"
        return if (variant == 0) "$time em ponto, eu olhei o relógio." else "Tudo aconteceu por volta $around."
    }

    /** « uma galinha », « dois peixes », « duas galinhas » : le nombre s'accorde au nom. */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String {
        val masculine = listOf("", "um só", "dois", "três", "quatro", "cinco")
        val feminine = listOf("", "uma só", "duas", "três", "quatro", "cinco")
        return when (topic) {
            Topic.POULETS -> "${feminine[n]} ${if (n == 1) "galinha" else "galinhas"}"
            Topic.POISSONS -> "${masculine[n]} ${if (n == 1) "peixe" else "peixes"}"
            else -> "${masculine[n]} ${if (n == 1) "balão" else "balões"}"
        }
    }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        val left = if (n == 1) "Sobrava" else "Sobravam"
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "$left $it na gaiola." else "Eu contei $it na gaiola."
            Topic.POISSONS -> if (variant == 0) "Tinha $it na bacia." else "Eu vi $it na bacia."
            else -> if (variant == 0) "Tinha $it na parede." else "Eu contei $it na parede."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "O céu: ${if (night) "noite fechada" else "dia claro"}, ${if (rain) "com chuva" else "tempo seco"}."

    override fun clock(hour: Int) = if (hour == 1) "O relógio marca uma hora." else "O relógio marca ${NUMBERS[hour]} horas."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> "Na gaiola há $it."
            Topic.POISSONS -> "Na bacia há $it."
            else -> "Na parede há $it."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) {
            return fill("%n fala %a: procure na foto o que [o|a] desmente.", parts[0].first, parts[0].second)
        }
        val said = parts.mapIndexed { i, (who, about) -> "${name(who)} ${if (i == 0) "fala " else ""}$about" }
        return "${said.dropLast(1).joinToString(", ")} e ${said.last()}: confira cada frase na foto."
    }
}
