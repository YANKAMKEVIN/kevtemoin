package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/**
 * Le hindi : le verbe s'accorde au genre de qui parle ou de qui l'on parle (« था », « थी »), le
 * possessif à l'objet possédé (« अवा की टोपी », « अवा का चश्मा »).
 */
internal object Hindi : Lexicon() {
    override val names =
        mapOf(
            "Awa" to "अवा",
            "Kofi" to "कोफ़ी",
            "Fatou" to "फ़ातू",
            "Moussa" to "मूसा",
            "Binta" to "बिंटा",
            "Ibrahim" to "इब्राहीम",
            "Esi" to "एसी",
            "Yao" to "याओ",
            "Ngozi" to "न्गोज़ी",
            "Chidi" to "चिडी",
            "Rokia" to "रोकिया",
            "Seydou" to "सेदू",
            "Coumba" to "कुम्बा",
            "Landry" to "लैंड्री",
            "Habiba" to "हबीबा",
            "Thierno" to "त्येर्नो",
            "Mariam" to "मरियम",
            "Patrice" to "पैट्रिस",
            "Djeneba" to "जेनेबा",
            "Ousmane" to "उस्मान",
            "Grâce" to "ग्रास",
            "Bakary" to "बकारी",
            "Adjoa" to "अजोआ",
            "Hervé" to "एर्वे",
            "Kadi" to "काडी",
            "Issa" to "ईसा",
            "Salimata" to "सलीमाता",
            "Wilfried" to "विल्फ़्रीड",
        )

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("तब तक दिन का पूरा उजाला था।", "दिन का समय था, सब कुछ साफ़ दिख रहा था।"),
                    listOf("तब तक घुप अँधेरा हो चुका था।", "रात को ढले काफ़ी देर हो चुकी थी।"),
                ),
            Topic.METEO to
                listOf(
                    listOf("बारिश की एक बूँद नहीं थी, सब सूखा था।", "मौसम बिल्कुल सूखा था।"),
                    listOf("मूसलाधार बारिश हो रही थी।", "ज़ोरों की बारिश हो रही थी, मुझे अच्छी तरह याद है।"),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("दुकान अभी खुली थी।", "दुकानदार ने अभी दुकान बंद नहीं की थी।"),
                    listOf("दुकान का शटर पहले ही गिर चुका था।", "दुकान का शटर बंद था।"),
                ),
            Topic.VITRE to
                listOf(
                    listOf("शीशा बिल्कुल सही-सलामत था, एक दरार तक नहीं।", "शीशे को किसी ने छुआ तक नहीं था।"),
                    listOf("शीशा पहले से टूटा हुआ था।", "शीशे में एक छेद था।"),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("लैंप बुझा हुआ था।", "लैंप नहीं जल रहा था।"),
                    listOf("लैंप जल रहा था।", "लैंप से पूरा कोना रोशन था।"),
                ),
            Topic.THE to
                listOf(
                    listOf("अभी किसी ने चाय नहीं डाली थी।", "चाय के गिलास खाली थे।"),
                    listOf("चाय अभी-अभी डाली गई थी, गरमागरम।", "चाय के गिलासों से अब भी भाप उठ रही थी।"),
                ),
            Topic.MOTO to
                listOf(
                    listOf("आस-पास कोई मोटरसाइकिल नहीं थी।", "वहाँ एक भी मोटरसाइकिल नहीं थी।"),
                    listOf("वहाँ एक मोटरसाइकिल खड़ी थी, ठीक सामने।", "सामने एक मोटरसाइकिल खड़ी थी, मुझे याद है।"),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("आस-पास एक भी बकरी नहीं थी।", "वहाँ कोई बकरी नहीं घूम रही थी।"),
                    listOf("एक बकरी वहाँ घूम रही थी।", "वहाँ एक बकरी थी, मैंने देखी थी।"),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("मेरे सिर पर कुछ नहीं था।", "मैं नंगे सिर [था|थी]।"),
                    listOf("मेरे सिर पर मेरी टोपी थी।", "मैंने हमेशा की तरह अपनी टोपी पहनी थी।"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("मैं अपना चश्मा भूल [गया था|गई थी]।", "मैंने चश्मा नहीं पहना था।"),
                    listOf("मैंने चश्मा पहना था, मैंने सब देखा।", "नाक पर चश्मा था, मुझे सब दिख रहा था।"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("मेरे हाथ खाली थे।", "मेरे हाथ में कुछ नहीं था।"),
                    listOf("मेरे हाथ में बस एक टोकरी थी।", "मैंने अपनी टोकरी हाथ में ले रखी थी।"),
                    listOf("मेरे हाथ में एक थैला था।", "मैं अपना थैला लिए हुए [था|थी], और कुछ नहीं।"),
                    listOf("मेरे हाथ में मेरा फ़ोन था।", "मैंने अपना फ़ोन पकड़ा हुआ था।"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("मुझे कोई पट्टी नहीं बँधी थी।", "मेरे दोनों हाथ बिल्कुल ठीक थे।"),
                    listOf("मेरे हाथ पर पट्टी बँधी थी।", "एक दिन पहले मेरे हाथ में चोट लगी थी।"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("मैं बिल्कुल [सूखा रहा|सूखी रही]।", "मुझ पर पानी की एक बूँद नहीं थी।"),
                    listOf("मैं पूरी तरह [भीगा हुआ था|भीगी हुई थी]।", "मैं सिर से पाँव तक [तर-बतर था|तर-बतर थी]।"),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n नंगे सिर [था|थी]।", "%n के सिर पर कुछ नहीं था।"),
                    listOf("%n ने टोपी पहनी थी।", "%n के सिर पर टोपी थी।"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n के पास चश्मा नहीं था।", "%n ने चश्मा नहीं पहना था।"),
                    listOf("%n ने अपना चश्मा पहना था।", "%n की नाक पर चश्मा था।"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n के हाथ खाली थे।", "%n के हाथ में कुछ नहीं था।"),
                    listOf("%n के हाथ में एक टोकरी थी।", "%n ने एक टोकरी पकड़ रखी थी।"),
                    listOf("%n के हाथ में एक थैला था।", "%n एक थैला लिए हुए [था|थी]।"),
                    listOf("%n के हाथ में अपना फ़ोन था।", "%n ने अपना फ़ोन पकड़ा हुआ था।"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n को कोई पट्टी नहीं बँधी थी।", "%n के हाथ बिल्कुल ठीक थे।"),
                    listOf("%n के हाथ पर पट्टी बँधी थी।", "%n के हाथ में पट्टी थी।"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n बिल्कुल [सूखा रहा था|सूखी रही थी]।", "%n पर पानी की एक बूँद नहीं थी।"),
                    listOf("%n पूरी तरह [भीगा हुआ था|भीगी हुई थी]।", "%n [तर-बतर था|तर-बतर थी]।"),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n के सिर पर कुछ नहीं है।", "%n ने टोपी पहनी है।"),
            Topic.LUNETTES to listOf("%n ने चश्मा नहीं पहना है।", "%n ने चश्मा पहना है।"),
            Topic.MAINS to listOf("%n के हाथ खाली हैं।", "%n के हाथ में टोकरी है।", "%n के हाथ में थैला है।", "%n के हाथ में फ़ोन है।"),
            Topic.BANDAGE to listOf("%n को कोई पट्टी नहीं बँधी है।", "%n के हाथ पर पट्टी बँधी है।"),
            Topic.MOUILLE to listOf("%n [सूखा|सूखी] है।", "%n [भीगा हुआ|भीगी हुई] है।"),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("दुकान खुली है।", "दुकान का शटर गिरा हुआ है।"),
            Topic.VITRE to listOf("शीशा सही-सलामत है।", "शीशा टूटा हुआ है।"),
            Topic.LAMPE to listOf("लैंप बुझा हुआ है।", "लैंप जल रहा है।"),
            Topic.THE to listOf("चाय के गिलास खाली हैं।", "चाय के गिलासों से भाप उठ रही है।"),
            Topic.MOTO to listOf("यहाँ कोई मोटरसाइकिल नहीं है।", "यहाँ एक मोटरसाइकिल है।"),
            Topic.CHEVRE to listOf("यहाँ कोई बकरी नहीं है।", "यहाँ एक बकरी है।"),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "समय के बारे में",
            Topic.MOMENT to "दिन के उजाले के बारे में",
            Topic.METEO to "मौसम के बारे में",
            Topic.BOUTIQUE to "दुकान के बारे में",
            Topic.VITRE to "शीशे के बारे में",
            Topic.LAMPE to "लैंप के बारे में",
            Topic.THE to "चाय के बारे में",
            Topic.POULETS to "मुर्गियों के बारे में",
            Topic.POISSONS to "मछलियों के बारे में",
            Topic.BALLONS to "गुब्बारों के बारे में",
            Topic.MOTO to "मोटरसाइकिलों के बारे में",
            Topic.CHEVRE to "बकरियों के बारे में",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "अपनी टोपी के बारे में",
            Topic.LUNETTES to "अपने चश्मे के बारे में",
            Topic.MAINS to "अपने हाथ की चीज़ के बारे में",
            Topic.BANDAGE to "अपनी पट्टी के बारे में",
            Topic.MOUILLE to "अपने कपड़ों के बारे में",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "%n की टोपी के बारे में",
            Topic.LUNETTES to "%n के चश्मे के बारे में",
            Topic.MAINS to "%n के हाथों के बारे में",
            Topic.BANDAGE to "%n की पट्टी के बारे में",
            Topic.MOUILLE to "%n के कपड़ों के बारे में",
        )

    override val areas =
        mapOf(
            Zone.SKY to "आसमान की तरफ़ देखो: वहाँ एक सुराग किसी गवाह को झूठा साबित करता है।",
            Zone.WALL to "मकानों की दीवारों की तरफ़ देखो: वहाँ एक सुराग किसी गवाह को झूठा साबित करता है।",
            Zone.PERSON to "लोगों की तरफ़ देखो: वहाँ एक सुराग किसी गवाह को झूठा साबित करता है।",
            Zone.GROUND to "ज़मीन की तरफ़ देखो: वहाँ एक सुराग किसी गवाह को झूठा साबित करता है।",
        )

    override val needDetail = "पहले सबूत: फ़ोटो में वह सुराग छुओ जो मेल नहीं खाता।"
    override val passerby = "मोहल्ले का एक राहगीर: यह गवाह नहीं है।"
    override val nothingOn = "%n में ऐसा कुछ नहीं जो किसी बयान को झुठलाए।"
    override val unmentioned = "कोई गवाह इसकी बात नहीं करता।"
    override val found = "यह किसी एक बयान से मेल नहीं खाता: झूठ कौन बोल रहा है?"
    override val confirmed = "जैसा %n ने कहा था: यहाँ सब ठीक है।"
    override val cleared = "%n सच [बोल रहा था|बोल रही थी]: यह सुराग उसकी बात को सही साबित करता है। बाकी बयान फिर से पढ़ो।"
    override val clearedUnrelated = "%n सच [बोल रहा था|बोल रही थी]: यह सुराग %a कुछ नहीं बताता। बाकी बयान फिर से पढ़ो।"
    override val solved = "%n ने झूठ बोला।"
    override val compare = "%a किसने बात की?"

    private val NUMBERS = listOf("", "एक", "दो", "तीन", "चार", "पाँच", "छह", "सात", "आठ", "नौ", "दस", "ग्यारह", "बारह")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ): String {
        val struck = if (hour == 1) "ठीक एक बजा था" else "ठीक ${NUMBERS[hour]} बजे थे"
        return if (variant == 0) "$struck, मैंने घड़ी देखी थी।" else "सब कुछ लगभग ${NUMBERS[hour]} बजे हुआ।"
    }

    /** « बस एक मुर्गी », « तीन मुर्गियाँ », « तीन गुब्बारे ». */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String {
        val noun =
            when (topic) {
                Topic.POULETS -> if (n == 1) "मुर्गी" else "मुर्गियाँ"
                Topic.POISSONS -> if (n == 1) "मछली" else "मछलियाँ"
                else -> if (n == 1) "गुब्बारा" else "गुब्बारे"
            }
        return if (n == 1) "बस एक $noun" else "${NUMBERS[n]} $noun"
    }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        val one = n == 1
        return when (topic) {
            Topic.POULETS ->
                if (variant ==
                    0
                ) {
                    "पिंजरे में $it ${if (one) "बची थी" else "बची थीं"}।"
                } else {
                    "मैंने पिंजरे में $it ${if (one) "गिनी" else "गिनीं"}।"
                }
            Topic.POISSONS ->
                if (variant == 0) "टब में $it ${if (one) "थी" else "थीं"}।" else "मैंने टब में $it ${if (one) "देखी" else "देखीं"}।"
            else ->
                if (variant == 0) "दीवार पर $it ${if (one) "था" else "थे"}।" else "मैंने दीवार पर $it ${if (one) "गिना" else "गिने"}।"
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "आसमान: ${if (night) "घुप अँधेरा" else "दिन का उजाला"}, ${if (rain) "बारिश हो रही है" else "मौसम सूखा है"}।"

    override fun clock(hour: Int) = if (hour == 1) "घड़ी में एक बजा है।" else "घड़ी में ${NUMBERS[hour]} बजे हैं।"

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n).removePrefix("बस ")
        val be = if (n == 1) "है" else "हैं"
        return when (topic) {
            Topic.POULETS -> "पिंजरे में $it $be।"
            Topic.POISSONS -> "टब में $it $be।"
            else -> "दीवार पर $it $be।"
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        val first = fill("%n %a [बोलता|बोलती] है", parts[0].first, parts[0].second)
        if (parts.size == 1) return "$first: फ़ोटो में वह ढूँढो जो उसकी बात को झुठलाए।"
        val rest = parts.drop(1).map { (who, about) -> "${name(who)} $about" }
        val list = (listOf(first) + rest.dropLast(1)).joinToString(", ") + " और " + rest.last()
        return "$list: हर बयान को फ़ोटो से मिलाओ।"
    }
}
