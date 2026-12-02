package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/**
 * Le bengali : pas de genre ; le possessif se soude au prénom (« আওয়ার », « ইব্রাহিমের ») et les
 * nombres prennent leur classificateur (« তিনটে মুরগি »).
 */
internal object Bengali : Lexicon() {
    override val names =
        mapOf(
            "Awa" to "আওয়া",
            "Kofi" to "কোফি",
            "Fatou" to "ফাতু",
            "Moussa" to "মুসা",
            "Binta" to "বিন্তা",
            "Ibrahim" to "ইব্রাহিম",
            "Esi" to "এসি",
            "Yao" to "ইয়াও",
            "Ngozi" to "এনগোজি",
            "Chidi" to "চিডি",
            "Rokia" to "রোকিয়া",
            "Seydou" to "সেইদু",
            "Coumba" to "কুম্বা",
            "Landry" to "ল্যান্ড্রি",
            "Habiba" to "হাবিবা",
            "Thierno" to "তিয়ের্নো",
            "Mariam" to "মারিয়াম",
            "Patrice" to "প্যাট্রিস",
            "Djeneba" to "জেনেবা",
            "Ousmane" to "উসমান",
            "Grâce" to "গ্রাস",
            "Bakary" to "বাকারি",
            "Adjoa" to "আজোয়া",
            "Hervé" to "এরভে",
            "Kadi" to "কাদি",
            "Issa" to "ঈসা",
            "Salimata" to "সালিমাতা",
            "Wilfried" to "উইলফ্রিড",
        )

    /** « আওয়ার » après une voyelle, « ইব্রাহিমের » après une consonne. */
    override fun genitive(who: Who): String {
        val shown = name(who)
        return if (shown.lastOrNull()?.let { it in VOWELS } == true) "${shown}র" else "$shownের"
    }

    private const val VOWELS = "ািীুূেৈোৌঅআইঈউঊএঐওঔ"

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("তখনও দিনের পুরো আলো ছিল।", "তখন দিন, সবকিছু পরিষ্কার দেখা যাচ্ছিল।"),
                    listOf("তখন ঘুটঘুটে অন্ধকার হয়ে গিয়েছিল।", "রাত নেমেছিল বেশ খানিক আগেই।"),
                ),
            Topic.METEO to
                listOf(
                    listOf("এক ফোঁটা বৃষ্টিও ছিল না, সব শুকনো ছিল।", "আবহাওয়া একদম শুকনো ছিল।"),
                    listOf("মুষলধারে বৃষ্টি হচ্ছিল।", "জোরে বৃষ্টি পড়ছিল, আমার স্পষ্ট মনে আছে।"),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("দোকান তখনও খোলা ছিল।", "দোকানদার তখনও দোকান বন্ধ করেনি।"),
                    listOf("দোকানের শাটার আগেই নামানো হয়ে গিয়েছিল।", "দোকানের শাটার বন্ধ ছিল।"),
                ),
            Topic.VITRE to
                listOf(
                    listOf("কাচটা একদম অক্ষত ছিল, একটা ফাটলও না।", "কেউ কাচটা ছোঁয়নি।"),
                    listOf("কাচটা আগে থেকেই ভাঙা ছিল।", "কাচটায় একটা ফুটো ছিল।"),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("বাতিটা নেভানো ছিল।", "বাতিটা জ্বলছিল না।"),
                    listOf("বাতিটা জ্বলছিল।", "বাতিটা পুরো কোণটা আলো করে রেখেছিল।"),
                ),
            Topic.THE to
                listOf(
                    listOf("তখনও কেউ চা ঢালেনি।", "চায়ের গ্লাসগুলো খালি ছিল।"),
                    listOf("চা সবে ঢালা হয়েছিল, গরম গরম।", "চায়ের গ্লাস থেকে তখনও ধোঁয়া উঠছিল।"),
                ),
            Topic.MOTO to
                listOf(
                    listOf("আশেপাশে কোনো মোটরসাইকেল ছিল না।", "সেখানে একটাও মোটরসাইকেল ছিল না।"),
                    listOf("ঠিক সামনে একটা মোটরসাইকেল ছিল।", "সামনে একটা মোটরসাইকেল দেখেছিলাম।"),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("আশেপাশে একটাও ছাগল ছিল না।", "কোনো ছাগল সেখানে ঘুরছিল না।"),
                    listOf("একটা ছাগল সেখানে ঘুরে বেড়াচ্ছিল।", "একটা ছাগল ছিল, আমি দেখেছি।"),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("আমার মাথায় কিছু ছিল না।", "আমি খালি মাথায় ছিলাম।"),
                    listOf("আমার মাথায় আমার টুপি ছিল।", "আমি বরাবরের মতো আমার টুপি পরে ছিলাম।"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("আমি চশমা আনতে ভুলে গিয়েছিলাম।", "আমি চশমা পরিনি।"),
                    listOf("আমার চোখে চশমা ছিল, সব দেখেছি।", "নাকে চশমা ছিল, সবকিছু দেখতে পাচ্ছিলাম।"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("আমার হাত খালি ছিল।", "আমার হাতে কিছুই ছিল না।"),
                    listOf("আমার হাতে একটা ঝুড়ি ছিল, ব্যস।", "আমি আমার ঝুড়িটা হাতে নিয়ে ছিলাম।"),
                    listOf("আমার হাতে একটা ব্যাগ ছিল।", "আমি আমার ব্যাগটা নিয়ে ছিলাম, আর কিছু না।"),
                    listOf("আমার হাতে আমার ফোন ছিল।", "আমি আমার ফোনটা ধরে ছিলাম।"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("আমার কোনো ব্যান্ডেজ ছিল না।", "আমার দুই হাতই একদম ঠিক ছিল।"),
                    listOf("আমার হাতে ব্যান্ডেজ বাঁধা ছিল।", "আগের দিন আমার হাতে চোট লেগেছিল।"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("আমি একদম শুকনো ছিলাম।", "আমার গায়ে এক ফোঁটা জলও ছিল না।"),
                    listOf("আমি ভিজে চুপচুপে হয়ে গিয়েছিলাম।", "আমি একেবারে ভিজে গিয়েছিলাম।"),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n খালি মাথায় ছিল।", "%g মাথায় কিছু ছিল না।"),
                    listOf("%n টুপি পরে ছিল।", "%g মাথায় একটা টুপি ছিল।"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%g চশমা ছিল না।", "%n চশমা পরেনি।"),
                    listOf("%n চশমা পরে ছিল।", "%g নাকে চশমা ছিল।"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%g হাত খালি ছিল।", "%n কিছুই ধরে ছিল না।"),
                    listOf("%n একটা ঝুড়ি ধরে ছিল।", "%g হাতে একটা ঝুড়ি ছিল।"),
                    listOf("%g হাতে একটা ব্যাগ ছিল।", "%n একটা ব্যাগ নিয়ে ছিল।"),
                    listOf("%g হাতে তার ফোন ছিল।", "%n তার ফোনটা ধরে ছিল।"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%g কোনো ব্যান্ডেজ ছিল না।", "%g হাত দুটো একদম ঠিক ছিল।"),
                    listOf("%g হাতে ব্যান্ডেজ বাঁধা ছিল।", "%g হাতে একটা ব্যান্ডেজ ছিল।"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n শুকনো ছিল।", "%g গায়ে এক ফোঁটা জলও ছিল না।"),
                    listOf("%n ভিজে চুপচুপে ছিল।", "%n একেবারে ভিজে গিয়েছিল।"),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n খালি মাথায়।", "%n টুপি পরে আছে।"),
            Topic.LUNETTES to listOf("%n চশমা পরেনি।", "%n চশমা পরে আছে।"),
            Topic.MAINS to listOf("%g হাত খালি।", "%n একটা ঝুড়ি ধরে আছে।", "%n একটা ব্যাগ ধরে আছে।", "%n একটা ফোন ধরে আছে।"),
            Topic.BANDAGE to listOf("%g কোনো ব্যান্ডেজ নেই।", "%g হাতে ব্যান্ডেজ বাঁধা।"),
            Topic.MOUILLE to listOf("%n শুকনো।", "%n ভিজে চুপচুপে।"),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("দোকান খোলা।", "দোকানের শাটার নামানো।"),
            Topic.VITRE to listOf("কাচটা অক্ষত।", "কাচটা ভাঙা।"),
            Topic.LAMPE to listOf("বাতিটা নেভানো।", "বাতিটা জ্বলছে।"),
            Topic.THE to listOf("চায়ের গ্লাসগুলো খালি।", "চায়ের গ্লাস থেকে ধোঁয়া উঠছে।"),
            Topic.MOTO to listOf("এখানে কোনো মোটরসাইকেল নেই।", "এখানে একটা মোটরসাইকেল আছে।"),
            Topic.CHEVRE to listOf("এখানে কোনো ছাগল নেই।", "এখানে একটা ছাগল আছে।"),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "সময় নিয়ে",
            Topic.MOMENT to "দিনের আলো নিয়ে",
            Topic.METEO to "আবহাওয়া নিয়ে",
            Topic.BOUTIQUE to "দোকান নিয়ে",
            Topic.VITRE to "কাচ নিয়ে",
            Topic.LAMPE to "বাতি নিয়ে",
            Topic.THE to "চা নিয়ে",
            Topic.POULETS to "মুরগি নিয়ে",
            Topic.POISSONS to "মাছ নিয়ে",
            Topic.BALLONS to "বেলুন নিয়ে",
            Topic.MOTO to "মোটরসাইকেল নিয়ে",
            Topic.CHEVRE to "ছাগল নিয়ে",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "নিজের টুপি নিয়ে",
            Topic.LUNETTES to "নিজের চশমা নিয়ে",
            Topic.MAINS to "নিজের হাতে কী ছিল তা নিয়ে",
            Topic.BANDAGE to "নিজের ব্যান্ডেজ নিয়ে",
            Topic.MOUILLE to "নিজের জামাকাপড় নিয়ে",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "%g টুপি নিয়ে",
            Topic.LUNETTES to "%g চশমা নিয়ে",
            Topic.MAINS to "%g হাত নিয়ে",
            Topic.BANDAGE to "%g ব্যান্ডেজ নিয়ে",
            Topic.MOUILLE to "%g জামাকাপড় নিয়ে",
        )

    override val areas =
        mapOf(
            Zone.SKY to "আকাশের দিকে তাকাও: সেখানে একটা সূত্র কোনো এক সাক্ষীকে মিথ্যা প্রমাণ করে।",
            Zone.WALL to "বাড়ির দেয়ালগুলোর দিকে তাকাও: সেখানে একটা সূত্র কোনো এক সাক্ষীকে মিথ্যা প্রমাণ করে।",
            Zone.PERSON to "লোকজনের দিকে তাকাও: সেখানে একটা সূত্র কোনো এক সাক্ষীকে মিথ্যা প্রমাণ করে।",
            Zone.GROUND to "মাটির দিকে তাকাও: সেখানে একটা সূত্র কোনো এক সাক্ষীকে মিথ্যা প্রমাণ করে।",
        )

    override val needDetail = "আগে প্রমাণ: ছবিতে যে সূত্রটা মিলছে না সেটা ছোঁও।"
    override val passerby = "পাড়ার এক পথচারী: সে সাক্ষী নয়।"
    override val nothingOn = "%g মধ্যে এমন কিছু নেই যা কোনো কথাকে মিথ্যা প্রমাণ করে।"
    override val unmentioned = "কোনো সাক্ষী এটা নিয়ে কিছু বলেনি।"
    override val found = "এটা একটা কথার সঙ্গে মিলছে না: কে মিথ্যা বলছে?"
    override val confirmed = "%n যেমন বলেছিল: এখানে সব ঠিক আছে।"
    override val cleared = "%n সত্যি বলছিল: এই সূত্রটা তার কথাই ঠিক প্রমাণ করে। বাকি কথাগুলো আবার পড়ো।"
    override val clearedUnrelated = "%n সত্যি বলছিল: এই সূত্রটা %a কিছুই বলে না। বাকি কথাগুলো আবার পড়ো।"
    override val solved = "%n মিথ্যা বলেছে।"
    override val compare = "%a কে বলেছিল?"

    /** Les heures et les nombres avec leur classificateur : « একটা », « দুটো », « তিনটে »… */
    private val COUNTED =
        listOf("", "একটা", "দুটো", "তিনটে", "চারটে", "পাঁচটা", "ছটা", "সাতটা", "আটটা", "নটা", "দশটা", "এগারোটা", "বারোটা")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ) = if (variant == 0) "তখন ঠিক ${COUNTED[hour]} বাজে, আমি ঘড়ি দেখেছিলাম।" else "সবকিছু ঘটেছিল ${COUNTED[hour]} নাগাদ।"

    private fun amount(
        topic: Topic,
        n: Int,
    ): String {
        val noun =
            when (topic) {
                Topic.POULETS -> "মুরগি"
                Topic.POISSONS -> "মাছ"
                else -> "বেলুন"
            }
        return if (n == 1) "মাত্র একটা $noun" else "${COUNTED[n]} $noun"
    }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "খাঁচায় $it বাকি ছিল।" else "আমি খাঁচায় $it গুনেছিলাম।"
            Topic.POISSONS -> if (variant == 0) "গামলায় $it ছিল।" else "আমি গামলায় $it দেখেছিলাম।"
            else -> if (variant == 0) "দেয়ালে $it ছিল।" else "আমি দেয়ালে $it গুনেছিলাম।"
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "আকাশ: ${if (night) "ঘুটঘুটে অন্ধকার" else "দিনের আলো"}, ${if (rain) "বৃষ্টি হচ্ছে" else "শুকনো আবহাওয়া"}।"

    override fun clock(hour: Int) = "ঘড়িতে ${COUNTED[hour]} বাজে।"

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n).removePrefix("মাত্র ")
        return when (topic) {
            Topic.POULETS -> "খাঁচায় $it আছে।"
            Topic.POISSONS -> "গামলায় $it আছে।"
            else -> "দেয়ালে $it আছে।"
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        val first = fill("%n %a বলছে", parts[0].first, parts[0].second)
        if (parts.size == 1) return "$first: ছবিতে খোঁজো কী তার কথাকে মিথ্যা প্রমাণ করে।"
        val rest = parts.drop(1).map { (who, about) -> "${name(who)} $about" }
        val list = (listOf(first) + rest.dropLast(1)).joinToString(", ") + " আর " + rest.last()
        return "$list: প্রতিটা কথা ছবির সঙ্গে মিলিয়ে দেখো।"
    }
}
