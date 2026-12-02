package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/**
 * L'arabe : verbes et adjectifs accordés au genre (« كان », « كانت »), heures en ordinaux féminins
 * (« الساعة الثالثة »), nombres avec duel et polarité de genre (« دجاجتان », « ثلاث دجاجات »,
 * « ثلاثة بالونات ») ; chaque quantité est sujet de sa phrase, donc toujours au nominatif.
 */
internal object Arabic : Lexicon() {
    override val names =
        mapOf(
            "Awa" to "آوا",
            "Kofi" to "كوفي",
            "Fatou" to "فاتو",
            "Moussa" to "موسى",
            "Binta" to "بنتا",
            "Ibrahim" to "إبراهيم",
            "Esi" to "إيسي",
            "Yao" to "ياو",
            "Ngozi" to "نغوزي",
            "Chidi" to "تشيدي",
            "Rokia" to "روكيا",
            "Seydou" to "سيدو",
            "Coumba" to "كومبا",
            "Landry" to "لاندري",
            "Habiba" to "حبيبة",
            "Thierno" to "تيرنو",
            "Mariam" to "مريم",
            "Patrice" to "باتريس",
            "Djeneba" to "جينيبا",
            "Ousmane" to "عثمان",
            "Grâce" to "غراس",
            "Bakary" to "باكاري",
            "Adjoa" to "أدجوا",
            "Hervé" to "إرفيه",
            "Kadi" to "كادي",
            "Issa" to "عيسى",
            "Salimata" to "سليماتا",
            "Wilfried" to "ويلفريد",
        )

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("كان النهار ما زال ساطعًا.", "كنا في وضح النهار، وكان كل شيء واضحًا."),
                    listOf("كان الظلام قد حلّ تمامًا.", "كان الليل قد هبط منذ مدة."),
                ),
            Topic.METEO to
                listOf(
                    listOf("لم تسقط قطرة مطر، كان كل شيء جافًّا.", "كان الجو جافًّا تمامًا."),
                    listOf("كانت السماء تمطر بغزارة.", "كان المطر ينهمر بقوة، أتذكر ذلك جيدًا."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("كان الدكان ما زال مفتوحًا.", "لم يكن صاحب الدكان قد أغلق بعد."),
                    listOf("كان الدكان قد أنزل ستارته المعدنية.", "كانت ستارة الدكان مغلقة."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("كان الزجاج سليمًا، بلا أي شرخ.", "لم يلمس أحد الزجاج."),
                    listOf("كان الزجاج مكسورًا من قبل.", "كان في الزجاج ثقب."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("كان المصباح مطفأً.", "لم يكن المصباح يضيء."),
                    listOf("كان المصباح مضاءً.", "كان المصباح ينير الزاوية كلها."),
                ),
            Topic.THE to
                listOf(
                    listOf("لم يكن أحد قد صبّ الشاي بعد.", "كانت كؤوس الشاي فارغة."),
                    listOf("كان الشاي قد صُبّ للتو، ساخنًا.", "كان البخار ما زال يتصاعد من كؤوس الشاي."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("لا دراجة نارية في الجوار.", "لم تكن هناك دراجة نارية واحدة."),
                    listOf("كانت هناك دراجة نارية، أمامنا مباشرة.", "رأيت دراجة نارية في الأمام."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("لا أثر لأي عنزة في المكان.", "لم تكن هناك عنزة تتجول."),
                    listOf("كانت عنزة تتجول هناك.", "كانت هناك عنزة، رأيتها بنفسي."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("لم يكن على رأسي شيء.", "كنت [حاسر|حاسرة] الرأس."),
                    listOf("كانت قبعتي على رأسي.", "كنت أرتدي قبعتي كالعادة."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("كنت قد نسيت نظارتي.", "لم أكن أضع نظارة."),
                    listOf("كنت أضع نظارتي، رأيت كل شيء.", "نظارتي على أنفي، كنت أرى كل شيء."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("كانت يداي فارغتين.", "لم أكن أحمل شيئًا في يدي."),
                    listOf("كنت أحمل سلة، هذا كل شيء.", "كانت سلتي في يدي."),
                    listOf("كانت في يدي حقيبة.", "كنت أحمل حقيبتي، لا شيء غيرها."),
                    listOf("كان هاتفي في يدي.", "كنت أمسك هاتفي."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("لم يكن على يدي أي ضماد.", "كانت يداي سليمتين تمامًا."),
                    listOf("كانت يدي مضمّدة.", "جُرحت يدي في اليوم السابق."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("بقيت [جافًّا|جافّة] تمامًا.", "لم تكن عليّ قطرة ماء."),
                    listOf("كنت [مبتلًّا|مبتلّة] حتى العظم.", "كنت [غارقًا|غارقة] في الماء من رأسي إلى قدميّ."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("[كان|كانت] %n [حاسر|حاسرة] الرأس.", "لم يكن على رأس %n شيء."),
                    listOf("[كان|كانت] %n [يرتدي|ترتدي] قبعة.", "كانت على رأس %n قبعة."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("لم تكن مع %n نظارة.", "لم [يكن|تكن] %n [يضع|تضع] نظارة."),
                    listOf("[كان|كانت] %n [يضع نظارته|تضع نظارتها].", "كانت نظارة %n على [أنفه|أنفها]."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("كانت يدا %n فارغتين.", "لم [يكن|تكن] %n [يحمل|تحمل] شيئًا."),
                    listOf("[كان|كانت] %n [يحمل|تحمل] سلة.", "كانت في يد %n سلة."),
                    listOf("كانت في يد %n حقيبة.", "[كان|كانت] %n [يحمل|تحمل] حقيبة."),
                    listOf("كان هاتف %n في [يده|يدها].", "[كان|كانت] %n [يمسك هاتفه|تمسك هاتفها]."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("لم يكن على يد %n أي ضماد.", "كانت يدا %n سليمتين تمامًا."),
                    listOf("كانت يد %n مضمّدة.", "كان على يد %n ضماد."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("[بقي|بقيت] %n [جافًّا|جافّة].", "لم تكن على %n قطرة ماء."),
                    listOf("[كان|كانت] %n [مبتلًّا|مبتلّة].", "[كان|كانت] %n [غارقًا|غارقة] في الماء."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n [حاسر|حاسرة] الرأس.", "%n [يرتدي|ترتدي] قبعة."),
            Topic.LUNETTES to listOf("%n لا [يضع|تضع] نظارة.", "%n [يضع|تضع] نظارة."),
            Topic.MAINS to listOf("يدا %n فارغتان.", "%n [يحمل|تحمل] سلة.", "%n [يحمل|تحمل] حقيبة.", "%n [يمسك|تمسك] هاتفًا."),
            Topic.BANDAGE to listOf("لا ضماد على يد %n.", "يد %n مضمّدة."),
            Topic.MOUILLE to listOf("%n [جافّ|جافّة].", "%n [مبتلّ|مبتلّة] تمامًا."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("الدكان مفتوح.", "الدكان أنزل ستارته."),
            Topic.VITRE to listOf("الزجاج سليم.", "الزجاج مكسور."),
            Topic.LAMPE to listOf("المصباح مطفأ.", "المصباح مضاء."),
            Topic.THE to listOf("كؤوس الشاي فارغة.", "البخار يتصاعد من كؤوس الشاي."),
            Topic.MOTO to listOf("لا دراجة نارية هنا.", "هنا دراجة نارية."),
            Topic.CHEVRE to listOf("لا عنزة هنا.", "هنا عنزة."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "عن الوقت",
            Topic.MOMENT to "عن ضوء النهار",
            Topic.METEO to "عن الطقس",
            Topic.BOUTIQUE to "عن الدكان",
            Topic.VITRE to "عن الزجاج",
            Topic.LAMPE to "عن المصباح",
            Topic.THE to "عن الشاي",
            Topic.POULETS to "عن الدجاج",
            Topic.POISSONS to "عن السمك",
            Topic.BALLONS to "عن البالونات",
            Topic.MOTO to "عن الدراجات النارية",
            Topic.CHEVRE to "عن الماعز",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "عن [قبعته|قبعتها]",
            Topic.LUNETTES to "عن [نظارته|نظارتها]",
            Topic.MAINS to "عمّا [كان يحمله|كانت تحمله]",
            Topic.BANDAGE to "عن [ضماده|ضمادها]",
            Topic.MOUILLE to "عن [ملابسه|ملابسها]",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "عن قبعة %n",
            Topic.LUNETTES to "عن نظارة %n",
            Topic.MAINS to "عن يدي %n",
            Topic.BANDAGE to "عن ضماد %n",
            Topic.MOUILLE to "عن ملابس %n",
        )

    override val areas =
        mapOf(
            Zone.SKY to "انظر نحو السماء: هناك تفصيل يكذّب أحد الشهود.",
            Zone.WALL to "انظر نحو واجهات البيوت: هناك تفصيل يكذّب أحد الشهود.",
            Zone.PERSON to "انظر نحو الناس: هناك تفصيل يكذّب أحد الشهود.",
            Zone.GROUND to "انظر نحو الأرض: هناك تفصيل يكذّب أحد الشهود.",
        )

    override val needDetail = "الدليل أولًا: المس في الصورة التفصيل الذي لا يتطابق."
    override val passerby = "مجرد عابر من الحي: ليس شاهدًا."
    override val nothingOn = "لا شيء في مظهر %n يكذّب أي جملة."
    override val unmentioned = "لا يتحدث عنه أي شاهد."
    override val found = "هذا لا يتطابق مع إحدى الجمل: من يكذب؟"
    override val confirmed = "كما [قال|قالت] %n: لا شيء غريب هنا."
    override val cleared = "[كان|كانت] %n [يقول|تقول] الحقيقة: هذا التفصيل [يؤيده|يؤيدها]. أعد قراءة الجمل الأخرى."
    override val clearedUnrelated = "[كان|كانت] %n [يقول|تقول] الحقيقة: هذا التفصيل لا يقول شيئًا %a. أعد قراءة الجمل الأخرى."
    override val solved = "[كذب|كذبت] %n."
    override val compare = "من تحدّث %a؟"

    /** Les heures sont des ordinaux féminins : « الواحدة », « الثالثة », « الحادية عشرة ». */
    private val HOURS =
        listOf(
            "",
            "الواحدة",
            "الثانية",
            "الثالثة",
            "الرابعة",
            "الخامسة",
            "السادسة",
            "السابعة",
            "الثامنة",
            "التاسعة",
            "العاشرة",
            "الحادية عشرة",
            "الثانية عشرة",
        )

    override fun saysHour(
        hour: Int,
        variant: Int,
    ) = if (variant == 0) "كانت الساعة ${HOURS[hour]} تمامًا، نظرت إلى الساعة." else "حدث كل شيء نحو الساعة ${HOURS[hour]}."

    /** Quantités au nominatif : 1 « واحدة », 2 duel, 3–5 nombre au genre opposé du nom. */
    private val AMOUNTS =
        mapOf(
            Topic.POULETS to listOf("", "دجاجة واحدة فقط", "دجاجتان", "ثلاث دجاجات", "أربع دجاجات", "خمس دجاجات"),
            Topic.POISSONS to listOf("", "سمكة واحدة فقط", "سمكتان", "ثلاث سمكات", "أربع سمكات", "خمس سمكات"),
            Topic.BALLONS to listOf("", "بالون واحد فقط", "بالونان", "ثلاثة بالونات", "أربعة بالونات", "خمسة بالونات"),
        )

    private fun amount(
        topic: Topic,
        n: Int,
    ): String = AMOUNTS.getValue(topic)[n]

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "بقيت في القفص $it." else "حسب عدّي، في القفص $it."
            Topic.POISSONS -> if (variant == 0) "كانت في الطست $it." else "في الطست كانت تسبح $it."
            // Un ou deux ballons : verbe au masculin ; au-delà, pluriel non humain au féminin.
            else -> if (variant == 0) "${if (n <= 2) "كان" else "كانت"} على الحائط $it." else "حسب عدّي، على الحائط $it."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "السماء: ${if (night) "ظلام دامس" else "وضح النهار"}، ${if (rain) "مطر غزير" else "جو جاف"}."

    override fun clock(hour: Int) = "الساعة تشير إلى ${HOURS[hour]}."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n).removeSuffix(" فقط")
        return when (topic) {
            Topic.POULETS -> "في القفص $it."
            Topic.POISSONS -> "في الطست $it."
            else -> "على الحائط $it."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        val first = fill("%n [يتحدث|تتحدث] %a", parts[0].first, parts[0].second)
        if (parts.size == 1) return fill("$first: ابحث في الصورة عمّا [يكذّبه|يكذّبها].", parts[0].first)
        val rest = parts.drop(1).map { (who, about) -> "و${name(who)} $about" }
        return (listOf(first) + rest).joinToString("، ") + ": تحقّق من كل جملة على الصورة."
    }
}
