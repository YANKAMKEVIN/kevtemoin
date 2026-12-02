package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/**
 * Le russe : passé accordé au genre (« был », « была »), prénoms déclinés après « у » et « о »
 * (« у Авы », « у Кофи » : les prénoms en -и, -у, -о ne se déclinent pas), nombres à trois formes
 * (« одна курица », « две курицы », « пять кур »).
 */
internal object Russian : Lexicon() {
    override val names =
        mapOf(
            "Awa" to "Ава",
            "Kofi" to "Кофи",
            "Fatou" to "Фату",
            "Moussa" to "Муса",
            "Binta" to "Бинта",
            "Ibrahim" to "Ибрагим",
            "Esi" to "Эси",
            "Yao" to "Яо",
            "Ngozi" to "Нгози",
            "Chidi" to "Чиди",
            "Rokia" to "Рокия",
            "Seydou" to "Сейду",
            "Coumba" to "Кумба",
            "Landry" to "Ландри",
            "Habiba" to "Хабиба",
            "Thierno" to "Тьерно",
            "Mariam" to "Мариам",
            "Patrice" to "Патрис",
            "Djeneba" to "Дженеба",
            "Ousmane" to "Усман",
            "Grâce" to "Грас",
            "Bakary" to "Бакари",
            "Adjoa" to "Аджоа",
            "Hervé" to "Эрве",
            "Kadi" to "Кади",
            "Issa" to "Исса",
            "Salimata" to "Салимата",
            "Wilfried" to "Вильфрид",
        )

    /** Génitif (« у Авы ») : seuls les prénoms en -а, -я et les masculins en consonne changent. */
    override val genitives =
        mapOf(
            "Awa" to "Авы",
            "Moussa" to "Мусы",
            "Binta" to "Бинты",
            "Ibrahim" to "Ибрагима",
            "Rokia" to "Рокии",
            "Coumba" to "Кумбы",
            "Habiba" to "Хабибы",
            "Patrice" to "Патриса",
            "Djeneba" to "Дженебы",
            "Ousmane" to "Усмана",
            "Issa" to "Иссы",
            "Salimata" to "Салиматы",
            "Wilfried" to "Вильфрида",
        )

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("Было ещё совсем светло.", "Был белый день, всё было отлично видно."),
                    listOf("Уже стояла кромешная тьма.", "Ночь давно уже наступила."),
                ),
            Topic.METEO to
                listOf(
                    listOf("Ни капли дождя, всё было сухо.", "Погода стояла совсем сухая."),
                    listOf("Лило как из ведра.", "Шёл сильный дождь, я хорошо помню."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("Лавка была ещё открыта.", "Лавочник ещё не закрылся."),
                    listOf("Лавка уже опустила рольставни.", "Рольставни лавки были опущены."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("Стекло было целым, ни трещинки.", "Стекло никто не трогал."),
                    listOf("Стекло уже было разбито.", "В стекле была дыра."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("Фонарь был выключен.", "Фонарь не горел."),
                    listOf("Фонарь горел.", "Фонарь освещал весь угол."),
                ),
            Topic.THE to
                listOf(
                    listOf("Чай ещё никто не разливал.", "Стаканы для чая были пустые."),
                    listOf("Чай только что разлили, горячий.", "Стаканы с чаем ещё дымились."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("Никакого мотоцикла поблизости.", "Там не было ни одного мотоцикла."),
                    listOf("Там стоял мотоцикл, прямо впереди.", "Впереди стоял мотоцикл, точно помню."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("Ни одной козы поблизости.", "Никакие козы там не бродили."),
                    listOf("Там бродила коза.", "Там была коза, точно помню."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("У меня ничего не было на голове.", "Я [был|была] без головного убора."),
                    listOf("На мне была моя шляпа.", "Я [был|была] в своей шляпе, как всегда."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("Я [забыл|забыла] очки.", "Я [был|была] без очков."),
                    listOf("Я [был|была] в очках, всё [видел|видела].", "Очки на носу — я всё [видел|видела]."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("У меня были пустые руки.", "Я ничего не [держал|держала] в руках."),
                    listOf("Я [держал|держала] корзину, и всё.", "У меня в руке была корзина."),
                    listOf("У меня в руке была сумка.", "Я [нёс|несла] свою сумку, больше ничего."),
                    listOf("У меня в руке был телефон.", "Я [держал|держала] свой телефон."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("У меня не было никакой повязки.", "Обе руки у меня были в полном порядке."),
                    listOf("У меня была перевязана рука.", "Накануне я [поранил|поранила] руку."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("Я [остался совсем сухим|осталась совсем сухой].", "На мне не было ни капли."),
                    listOf("Я [промок|промокла] до нитки.", "Я [был весь мокрый|была вся мокрая]."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n [был|была] без головного убора.", "У %g ничего не было на голове."),
                    listOf("%n [был|была] в шляпе.", "%n [носил|носила] шляпу."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n [был|была] без очков.", "%n не [носил|носила] очков."),
                    listOf("%n [был|была] в очках.", "У %g на носу были очки."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("У %g были пустые руки.", "%n ничего не [держал|держала]."),
                    listOf("%n [держал|держала] корзину.", "У %g в руке была корзина."),
                    listOf("У %g в руке была сумка.", "%n [нёс|несла] сумку."),
                    listOf("У %g в руке был телефон.", "%n [держал|держала] телефон."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("У %g не было никакой повязки.", "Руки у %g были в полном порядке."),
                    listOf("У %g была перевязана рука.", "У %g на руке была повязка."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n [остался сухим|осталась сухой].", "%n [был совсем сухой|была совсем сухая]."),
                    listOf("%n [промок|промокла] насквозь.", "%n [был весь мокрый|была вся мокрая]."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n без головного убора.", "%n в шляпе."),
            Topic.LUNETTES to listOf("%n без очков.", "%n в очках."),
            Topic.MAINS to listOf("У %g пустые руки.", "%n держит корзину.", "%n держит сумку.", "%n держит телефон."),
            Topic.BANDAGE to listOf("У %g нет повязки.", "У %g перевязана рука."),
            Topic.MOUILLE to listOf("%n [сухой|сухая].", "%n [промок|промокла] насквозь."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("Лавка открыта.", "Рольставни лавки опущены."),
            Topic.VITRE to listOf("Стекло целое.", "Стекло разбито."),
            Topic.LAMPE to listOf("Фонарь не горит.", "Фонарь горит."),
            Topic.THE to listOf("Стаканы для чая пустые.", "Стаканы с чаем дымятся."),
            Topic.MOTO to listOf("Мотоцикла здесь нет.", "Здесь стоит мотоцикл."),
            Topic.CHEVRE to listOf("Козы здесь нет.", "Здесь есть коза."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "о времени",
            Topic.MOMENT to "о дневном свете",
            Topic.METEO to "о погоде",
            Topic.BOUTIQUE to "о лавке",
            Topic.VITRE to "о стекле",
            Topic.LAMPE to "о фонаре",
            Topic.THE to "о чае",
            Topic.POULETS to "о курах",
            Topic.POISSONS to "о рыбах",
            Topic.BALLONS to "о шариках",
            Topic.MOTO to "о мотоциклах",
            Topic.CHEVRE to "о козах",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "о своей шляпе",
            Topic.LUNETTES to "о своих очках",
            Topic.MAINS to "о том, что [он держал|она держала] в руках",
            Topic.BANDAGE to "о своей повязке",
            Topic.MOUILLE to "о своей одежде",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "о шляпе %g",
            Topic.LUNETTES to "об очках %g",
            Topic.MAINS to "о руках %g",
            Topic.BANDAGE to "о повязке %g",
            Topic.MOUILLE to "об одежде %g",
        )

    override val areas =
        mapOf(
            Zone.SKY to "Посмотри на небо: там есть деталь, которая опровергает одного из свидетелей.",
            Zone.WALL to "Посмотри на стены домов: там есть деталь, которая опровергает одного из свидетелей.",
            Zone.PERSON to "Посмотри на людей: там есть деталь, которая опровергает одного из свидетелей.",
            Zone.GROUND to "Посмотри на землю: там есть деталь, которая опровергает одного из свидетелей.",
        )

    override val needDetail = "Сначала доказательство: коснись на фото детали, которая не сходится."
    override val passerby = "Просто прохожий: он не свидетель."
    override val nothingOn = "В облике %g ничто не опровергает ни одной фразы."
    override val unmentioned = "Об этом не говорит ни один свидетель."
    override val found = "Это не сходится с одной из фраз: кто врёт?"
    override val confirmed = "Как и [сказал|сказала] %n: тут всё сходится."
    override val cleared = "%n [говорил|говорила] правду: эта деталь это подтверждает. Перечитай другие фразы."
    override val clearedUnrelated = "%n [говорил|говорила] правду: эта деталь ничего не говорит %a. Перечитай другие фразы."
    override val solved = "%n [солгал|солгала]."
    override val compare = "Кто говорил %a?"

    /** « три часа », « пять часов », « час » (1 ч.). */
    private val HOURS =
        listOf(
            "",
            "час",
            "два часа",
            "три часа",
            "четыре часа",
            "пять часов",
            "шесть часов",
            "семь часов",
            "восемь часов",
            "девять часов",
            "десять часов",
            "одиннадцать часов",
            "двенадцать часов",
        )

    /** Après « около » : génitif (« около трёх », « около часа »). */
    private val AROUND =
        listOf("", "часа", "двух", "трёх", "четырёх", "пяти", "шести", "семи", "восьми", "девяти", "десяти", "одиннадцати", "двенадцати")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ): String {
        val was = if (hour == 1) "Был ровно час" else "Было ровно ${HOURS[hour]}"
        return if (variant == 0) "$was, я точно знаю." else "Всё случилось около ${AROUND[hour]}."
    }

    /** [одна, две…, пять] + nom au singulier, au génitif singulier (2–4) ou au génitif pluriel (5). */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String {
        val (numbers, forms) =
            when (topic) {
                Topic.POULETS -> FEMININE to listOf("курица", "курицы", "кур")
                Topic.POISSONS -> FEMININE to listOf("рыба", "рыбы", "рыб")
                else -> MASCULINE to listOf("шарик", "шарика", "шариков")
            }
        val form =
            when (n) {
                1 -> forms[0]
                in 2..4 -> forms[1]
                else -> forms[2]
            }
        return "${numbers[n]} $form"
    }

    private val FEMININE = listOf("", "всего одна", "две", "три", "четыре", "пять")
    private val MASCULINE = listOf("", "всего один", "два", "три", "четыре", "пять")

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        val one = n == 1
        return when (topic) {
            Topic.POULETS ->
                if (variant == 0) "В клетке ${if (one) "оставалась" else "оставалось"} $it." else "По моему счёту, в клетке $it."
            Topic.POISSONS ->
                if (variant == 0) "В тазу ${if (one) "была" else "было"} $it." else "В тазу ${if (one) "плавала" else "плавало"} $it."
            else ->
                if (variant == 0) "На стене ${if (one) "висел" else "висело"} $it." else "По моему счёту, на стене $it."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "Небо: ${if (night) "кромешная тьма" else "белый день"}, ${if (rain) "идёт дождь" else "сухо"}."

    override fun clock(hour: Int) = "Часы показывают ${if (hour == 1) "ровно час" else HOURS[hour]}."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n).removePrefix("всего ")
        return when (topic) {
            Topic.POULETS -> "В клетке $it."
            Topic.POISSONS -> "В тазу $it."
            else -> "На стене $it."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) {
            return fill("%n говорит %a: найди на фото, что [его|её] опровергает.", parts[0].first, parts[0].second)
        }
        val said = parts.mapIndexed { i, (who, about) -> "${name(who)} ${if (i == 0) "говорит" else "—"} $about" }
        return "${said.dropLast(1).joinToString(", ")} и ${said.last()}: проверь каждую фразу по фото."
    }
}
