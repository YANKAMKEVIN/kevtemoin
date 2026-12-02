package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/** L'anglais. « %g » y devient « Kofi’s ». */
internal object English : Lexicon() {
    override fun genitive(who: Who): String = "${name(who)}’s"

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("It was still broad daylight.", "It was the middle of the day, you could see everything."),
                    listOf("It was already pitch dark.", "Night had fallen a while before."),
                ),
            Topic.METEO to
                listOf(
                    listOf("Not a drop of rain, everything was dry.", "The weather was nice and dry."),
                    listOf("It was pouring with rain.", "The rain was coming down hard, I remember."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("The shop was still open.", "The shopkeeper hadn’t closed up yet."),
                    listOf("The shop had already pulled its shutter down.", "The shop’s shutter was down."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("The window was intact, not a single crack.", "Nobody had touched the window."),
                    listOf("The window was already broken.", "There was a hole in the window."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("The lamp was off.", "The lamp wasn’t shining."),
                    listOf("The lamp was on.", "The lamp lit up the whole corner."),
                ),
            Topic.THE to
                listOf(
                    listOf("Nobody had poured the tea yet.", "The tea glasses were empty."),
                    listOf("The tea had just been poured, piping hot.", "The tea glasses were still steaming."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("No motorbike anywhere around.", "There wasn’t a single motorbike."),
                    listOf("A motorbike was there, right in front.", "I saw a motorbike out front."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("Not a single goat around.", "There were no goats wandering about."),
                    listOf("A goat was wandering around.", "There was a goat, I saw it."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("I had nothing on my head.", "I was bareheaded."),
                    listOf("I had my hat on.", "I was wearing my hat, as always."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("I’d forgotten my glasses.", "I wasn’t wearing glasses."),
                    listOf("I had my glasses on, I saw everything.", "Glasses on my nose, I could see it all."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("My hands were empty.", "I wasn’t holding anything."),
                    listOf("I was holding a basket, that’s all.", "I had my basket in my hand."),
                    listOf("I had a bag in my hand.", "I was carrying my bag, nothing else."),
                    listOf("I had my phone in my hand.", "I was holding my phone."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("I didn’t have a single bandage.", "Both my hands were perfectly fine."),
                    listOf("My hand was bandaged.", "I’d hurt my hand the day before."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("I’d stayed nice and dry.", "Not a drop of water on me."),
                    listOf("I was soaked to the bone.", "I was dripping wet."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n was bareheaded.", "%n had nothing on [his|her] head."),
                    listOf("%n was wearing a hat.", "%n had a hat on."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n had no glasses.", "%n wasn’t wearing glasses."),
                    listOf("%n was wearing [his|her] glasses.", "%n had [his|her] glasses on."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n’s hands were empty.", "%n wasn’t holding anything."),
                    listOf("%n was holding a basket.", "%n had a basket in [his|her] hand."),
                    listOf("%n had a bag in [his|her] hand.", "%n was carrying a bag."),
                    listOf("%n had [his|her] phone in [his|her] hand.", "%n was holding [his|her] phone."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n didn’t have a single bandage.", "%g hands were perfectly fine."),
                    listOf("%g hand was bandaged.", "%n had a bandage on [his|her] hand."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n had stayed dry.", "%n didn’t have a drop of water on [him|her]."),
                    listOf("%n was soaked.", "%n was dripping wet."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n is bareheaded.", "%n is wearing a hat."),
            Topic.LUNETTES to listOf("%n isn’t wearing glasses.", "%n is wearing glasses."),
            Topic.MAINS to listOf("%g hands are empty.", "%n is holding a basket.", "%n is holding a bag.", "%n is holding a phone."),
            Topic.BANDAGE to listOf("%n has no bandage.", "%g hand is bandaged."),
            Topic.MOUILLE to listOf("%n is dry.", "%n is soaked."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("The shop is open.", "The shop has its shutter down."),
            Topic.VITRE to listOf("The window is intact.", "The window is broken."),
            Topic.LAMPE to listOf("The lamp is off.", "The lamp is on."),
            Topic.THE to listOf("The tea glasses are empty.", "The tea glasses are steaming."),
            Topic.MOTO to listOf("No motorbike here.", "A motorbike is here."),
            Topic.CHEVRE to listOf("No goat here.", "A goat is here."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "the time",
            Topic.MOMENT to "the daylight",
            Topic.METEO to "the weather",
            Topic.BOUTIQUE to "the shop",
            Topic.VITRE to "the window",
            Topic.LAMPE to "the lamp",
            Topic.THE to "the tea",
            Topic.POULETS to "the chickens",
            Topic.POISSONS to "the fish",
            Topic.BALLONS to "the balloons",
            Topic.MOTO to "motorbikes",
            Topic.CHEVRE to "goats",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "[his|her] hat",
            Topic.LUNETTES to "[his|her] glasses",
            Topic.MAINS to "what [he|she] was holding",
            Topic.BANDAGE to "[his|her] bandage",
            Topic.MOUILLE to "[his|her] clothes",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "%g hat",
            Topic.LUNETTES to "%g glasses",
            Topic.MAINS to "%g hands",
            Topic.BANDAGE to "%g bandage",
            Topic.MOUILLE to "%g clothes",
        )

    override val areas =
        mapOf(
            Zone.SKY to "Look at the sky: a detail there proves a witness wrong.",
            Zone.WALL to "Look at the walls: a detail there proves a witness wrong.",
            Zone.PERSON to "Look at the people: a detail there proves a witness wrong.",
            Zone.GROUND to "Look at the ground: a detail there proves a witness wrong.",
        )

    override val needDetail = "Proof first: tap the detail in the photo that doesn’t add up."
    override val passerby = "Just someone passing by: they’re not a witness."
    override val nothingOn = "Nothing about %n contradicts what anyone said."
    override val unmentioned = "No witness mentions it."
    override val found = "That doesn’t match one of the statements: who’s lying?"
    override val confirmed = "Just as %n said: nothing wrong here."
    override val cleared = "%n was telling the truth: this detail proves [him|her] right. Read the other statements again."
    override val clearedUnrelated = "%n was telling the truth: this detail says nothing about %a. Read the other statements again."
    override val solved = "%n lied."
    override val compare = "Who talked about %a?"

    private val WORDS = listOf("", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve")

    private fun oclock(h: Int) = "${WORDS[h]} o’clock"

    override fun saysHour(
        hour: Int,
        variant: Int,
    ) = if (variant == 0) "It was ${oclock(hour)} sharp, I checked the time." else "It all happened around ${oclock(hour)}."

    /** « one chicken », « three fish » : « fish » ne change pas au pluriel. */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String {
        val number = if (n == 1) "just one" else WORDS[n]
        val noun =
            when (topic) {
                Topic.POULETS -> if (n == 1) "chicken" else "chickens"
                Topic.POISSONS -> "fish"
                else -> if (n == 1) "balloon" else "balloons"
            }
        return "$number $noun"
    }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        val left = if (n == 1) "There was $it left in the cage." else "There were $it left in the cage."
        val basin = if (n == 1) "There was $it in the basin." else "There were $it in the basin."
        val wall = if (n == 1) "There was $it on the wall." else "There were $it on the wall."
        return when (topic) {
            Topic.POULETS -> if (variant == 0) left else "I counted $it in the cage."
            Topic.POISSONS -> if (variant == 0) basin else "I saw $it in the basin."
            else -> if (variant == 0) wall else "I counted $it on the wall."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "The sky: ${if (night) "pitch dark" else "broad daylight"}, ${if (rain) "pouring rain" else "dry weather"}."

    override fun clock(hour: Int) = "The clock says ${oclock(hour)}."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> "The cage holds $it."
            Topic.POISSONS -> "The basin holds $it."
            else -> if (n == 1) "There’s $it on the wall." else "There are $it on the wall."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) {
            return fill("%n talks about %a: look in the photo for what proves [him|her] wrong.", parts[0].first, parts[0].second)
        }
        val said = parts.mapIndexed { i, (who, about) -> "${name(who)} ${if (i == 0) "talks about " else ""}$about" }
        return "${said.dropLast(1).joinToString(", ")} and ${said.last()}: check each statement against the photo."
    }
}
