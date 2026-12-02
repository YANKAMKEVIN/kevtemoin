package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/**
 * L'ourdou : comme le hindi, le verbe s'accorde au genre (« تھا », « تھی ») et le possessif à l'objet
 * possédé (« آوا کی ٹوپی ») ; ponctuation arabe (« ۔ », « ، », « ؟ »).
 */
internal object Urdu : Lexicon() {
    override val names =
        mapOf(
            "Awa" to "آوا",
            "Kofi" to "کوفی",
            "Fatou" to "فاتو",
            "Moussa" to "موسیٰ",
            "Binta" to "بنتا",
            "Ibrahim" to "ابراہیم",
            "Esi" to "ایسی",
            "Yao" to "یاؤ",
            "Ngozi" to "نگوزی",
            "Chidi" to "چیدی",
            "Rokia" to "روکیا",
            "Seydou" to "سیدو",
            "Coumba" to "کومبا",
            "Landry" to "لینڈری",
            "Habiba" to "حبیبہ",
            "Thierno" to "تیئرنو",
            "Mariam" to "مریم",
            "Patrice" to "پیٹرس",
            "Djeneba" to "جینیبا",
            "Ousmane" to "عثمان",
            "Grâce" to "گراس",
            "Bakary" to "باکاری",
            "Adjoa" to "اجوا",
            "Hervé" to "ایروے",
            "Kadi" to "کادی",
            "Issa" to "عیسیٰ",
            "Salimata" to "سلیماتا",
            "Wilfried" to "ولفریڈ",
        )

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("اس وقت تک دن کا پورا اجالا تھا۔", "دن کا وقت تھا، سب کچھ صاف دکھائی دے رہا تھا۔"),
                    listOf("اس وقت تک گھپ اندھیرا ہو چکا تھا۔", "رات ڈھلے کافی دیر ہو چکی تھی۔"),
                ),
            Topic.METEO to
                listOf(
                    listOf("بارش کی ایک بوند نہیں تھی، سب خشک تھا۔", "موسم بالکل خشک تھا۔"),
                    listOf("موسلا دھار بارش ہو رہی تھی۔", "زوروں کی بارش ہو رہی تھی، مجھے اچھی طرح یاد ہے۔"),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("دکان ابھی کھلی تھی۔", "دکاندار نے ابھی دکان بند نہیں کی تھی۔"),
                    listOf("دکان کا شٹر پہلے ہی گر چکا تھا۔", "دکان کا شٹر بند تھا۔"),
                ),
            Topic.VITRE to
                listOf(
                    listOf("شیشہ بالکل سلامت تھا، ایک دراڑ تک نہیں۔", "شیشے کو کسی نے چھوا تک نہیں تھا۔"),
                    listOf("شیشہ پہلے سے ٹوٹا ہوا تھا۔", "شیشے میں ایک سوراخ تھا۔"),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("لیمپ بجھا ہوا تھا۔", "لیمپ نہیں جل رہا تھا۔"),
                    listOf("لیمپ جل رہا تھا۔", "لیمپ سے پورا کونا روشن تھا۔"),
                ),
            Topic.THE to
                listOf(
                    listOf("ابھی کسی نے چائے نہیں ڈالی تھی۔", "چائے کے گلاس خالی تھے۔"),
                    listOf("چائے ابھی ابھی ڈالی گئی تھی، گرما گرم۔", "چائے کے گلاسوں سے اب بھی بھاپ اٹھ رہی تھی۔"),
                ),
            Topic.MOTO to
                listOf(
                    listOf("آس پاس کوئی موٹر سائیکل نہیں تھی۔", "وہاں ایک بھی موٹر سائیکل نہیں تھی۔"),
                    listOf("وہاں ایک موٹر سائیکل کھڑی تھی، بالکل سامنے۔", "سامنے ایک موٹر سائیکل کھڑی تھی، مجھے یاد ہے۔"),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("آس پاس ایک بھی بکری نہیں تھی۔", "وہاں کوئی بکری نہیں گھوم رہی تھی۔"),
                    listOf("ایک بکری وہاں گھوم رہی تھی۔", "وہاں ایک بکری تھی، میں نے دیکھی تھی۔"),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("میرے سر پر کچھ نہیں تھا۔", "میں ننگے سر [تھا|تھی]۔"),
                    listOf("میرے سر پر میری ٹوپی تھی۔", "میں نے ہمیشہ کی طرح اپنی ٹوپی پہنی تھی۔"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("میں اپنی عینک بھول [گیا تھا|گئی تھی]۔", "میں نے عینک نہیں لگائی تھی۔"),
                    listOf("میں نے عینک لگائی تھی، میں نے سب دیکھا۔", "ناک پر عینک تھی، مجھے سب نظر آ رہا تھا۔"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("میرے ہاتھ خالی تھے۔", "میرے ہاتھ میں کچھ نہیں تھا۔"),
                    listOf("میرے ہاتھ میں بس ایک ٹوکری تھی۔", "میں نے اپنی ٹوکری ہاتھ میں لے رکھی تھی۔"),
                    listOf("میرے ہاتھ میں ایک تھیلا تھا۔", "میں اپنا تھیلا لیے ہوئے [تھا|تھی]، اور کچھ نہیں۔"),
                    listOf("میرے ہاتھ میں میرا فون تھا۔", "میں نے اپنا فون پکڑا ہوا تھا۔"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("مجھے کوئی پٹی نہیں بندھی تھی۔", "میرے دونوں ہاتھ بالکل ٹھیک تھے۔"),
                    listOf("میرے ہاتھ پر پٹی بندھی تھی۔", "ایک دن پہلے میرے ہاتھ میں چوٹ لگی تھی۔"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("میں بالکل [سوکھا رہا|سوکھی رہی]۔", "مجھ پر پانی کی ایک بوند نہیں تھی۔"),
                    listOf("میں پوری طرح [بھیگا ہوا تھا|بھیگی ہوئی تھی]۔", "میں سر سے پاؤں تک [شرابور تھا|شرابور تھی]۔"),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n ننگے سر [تھا|تھی]۔", "%n کے سر پر کچھ نہیں تھا۔"),
                    listOf("%n نے ٹوپی پہنی تھی۔", "%n کے سر پر ٹوپی تھی۔"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n کے پاس عینک نہیں تھی۔", "%n نے عینک نہیں لگائی تھی۔"),
                    listOf("%n نے اپنی عینک لگائی تھی۔", "%n کی ناک پر عینک تھی۔"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n کے ہاتھ خالی تھے۔", "%n کے ہاتھ میں کچھ نہیں تھا۔"),
                    listOf("%n کے ہاتھ میں ایک ٹوکری تھی۔", "%n نے ایک ٹوکری پکڑ رکھی تھی۔"),
                    listOf("%n کے ہاتھ میں ایک تھیلا تھا۔", "%n ایک تھیلا لیے ہوئے [تھا|تھی]۔"),
                    listOf("%n کے ہاتھ میں اپنا فون تھا۔", "%n نے اپنا فون پکڑا ہوا تھا۔"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n کو کوئی پٹی نہیں بندھی تھی۔", "%n کے ہاتھ بالکل ٹھیک تھے۔"),
                    listOf("%n کے ہاتھ پر پٹی بندھی تھی۔", "%n کے ہاتھ میں پٹی تھی۔"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n بالکل [سوکھا رہا تھا|سوکھی رہی تھی]۔", "%n پر پانی کی ایک بوند نہیں تھی۔"),
                    listOf("%n پوری طرح [بھیگا ہوا تھا|بھیگی ہوئی تھی]۔", "%n [شرابور تھا|شرابور تھی]۔"),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n کے سر پر کچھ نہیں ہے۔", "%n نے ٹوپی پہنی ہے۔"),
            Topic.LUNETTES to listOf("%n نے عینک نہیں لگائی۔", "%n نے عینک لگائی ہے۔"),
            Topic.MAINS to listOf("%n کے ہاتھ خالی ہیں۔", "%n کے ہاتھ میں ٹوکری ہے۔", "%n کے ہاتھ میں تھیلا ہے۔", "%n کے ہاتھ میں فون ہے۔"),
            Topic.BANDAGE to listOf("%n کو کوئی پٹی نہیں بندھی۔", "%n کے ہاتھ پر پٹی بندھی ہے۔"),
            Topic.MOUILLE to listOf("%n [سوکھا|سوکھی] ہے۔", "%n [بھیگا ہوا|بھیگی ہوئی] ہے۔"),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("دکان کھلی ہے۔", "دکان کا شٹر گرا ہوا ہے۔"),
            Topic.VITRE to listOf("شیشہ سلامت ہے۔", "شیشہ ٹوٹا ہوا ہے۔"),
            Topic.LAMPE to listOf("لیمپ بجھا ہوا ہے۔", "لیمپ جل رہا ہے۔"),
            Topic.THE to listOf("چائے کے گلاس خالی ہیں۔", "چائے کے گلاسوں سے بھاپ اٹھ رہی ہے۔"),
            Topic.MOTO to listOf("یہاں کوئی موٹر سائیکل نہیں ہے۔", "یہاں ایک موٹر سائیکل ہے۔"),
            Topic.CHEVRE to listOf("یہاں کوئی بکری نہیں ہے۔", "یہاں ایک بکری ہے۔"),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "وقت کے بارے میں",
            Topic.MOMENT to "دن کی روشنی کے بارے میں",
            Topic.METEO to "موسم کے بارے میں",
            Topic.BOUTIQUE to "دکان کے بارے میں",
            Topic.VITRE to "شیشے کے بارے میں",
            Topic.LAMPE to "لیمپ کے بارے میں",
            Topic.THE to "چائے کے بارے میں",
            Topic.POULETS to "مرغیوں کے بارے میں",
            Topic.POISSONS to "مچھلیوں کے بارے میں",
            Topic.BALLONS to "غباروں کے بارے میں",
            Topic.MOTO to "موٹر سائیکلوں کے بارے میں",
            Topic.CHEVRE to "بکریوں کے بارے میں",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "اپنی ٹوپی کے بارے میں",
            Topic.LUNETTES to "اپنی عینک کے بارے میں",
            Topic.MAINS to "اپنے ہاتھ کی چیز کے بارے میں",
            Topic.BANDAGE to "اپنی پٹی کے بارے میں",
            Topic.MOUILLE to "اپنے کپڑوں کے بارے میں",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "%n کی ٹوپی کے بارے میں",
            Topic.LUNETTES to "%n کی عینک کے بارے میں",
            Topic.MAINS to "%n کے ہاتھوں کے بارے میں",
            Topic.BANDAGE to "%n کی پٹی کے بارے میں",
            Topic.MOUILLE to "%n کے کپڑوں کے بارے میں",
        )

    override val areas =
        mapOf(
            Zone.SKY to "آسمان کی طرف دیکھو: وہاں ایک سراغ کسی گواہ کو جھوٹا ثابت کرتا ہے۔",
            Zone.WALL to "مکانوں کی دیواروں کی طرف دیکھو: وہاں ایک سراغ کسی گواہ کو جھوٹا ثابت کرتا ہے۔",
            Zone.PERSON to "لوگوں کی طرف دیکھو: وہاں ایک سراغ کسی گواہ کو جھوٹا ثابت کرتا ہے۔",
            Zone.GROUND to "زمین کی طرف دیکھو: وہاں ایک سراغ کسی گواہ کو جھوٹا ثابت کرتا ہے۔",
        )

    override val needDetail = "پہلے ثبوت: تصویر میں وہ سراغ چھوؤ جو میل نہیں کھاتا۔"
    override val passerby = "محلے کا ایک راہگیر: یہ گواہ نہیں ہے۔"
    override val nothingOn = "%n میں ایسا کچھ نہیں جو کسی بیان کو جھٹلائے۔"
    override val unmentioned = "کوئی گواہ اس کی بات نہیں کرتا۔"
    override val found = "یہ کسی ایک بیان سے میل نہیں کھاتا: جھوٹ کون بول رہا ہے؟"
    override val confirmed = "جیسا %n نے کہا تھا: یہاں سب ٹھیک ہے۔"
    override val cleared = "%n سچ [بول رہا تھا|بول رہی تھی]: یہ سراغ اس کی بات کو سچ ثابت کرتا ہے۔ باقی بیان پھر سے پڑھو۔"
    override val clearedUnrelated = "%n سچ [بول رہا تھا|بول رہی تھی]: یہ سراغ %a کچھ نہیں بتاتا۔ باقی بیان پھر سے پڑھو۔"
    override val solved = "%n نے جھوٹ بولا۔"
    override val compare = "%a کس نے بات کی؟"

    private val NUMBERS = listOf("", "ایک", "دو", "تین", "چار", "پانچ", "چھ", "سات", "آٹھ", "نو", "دس", "گیارہ", "بارہ")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ): String {
        val struck = if (hour == 1) "ٹھیک ایک بجا تھا" else "ٹھیک ${NUMBERS[hour]} بجے تھے"
        return if (variant == 0) "$struck، میں نے گھڑی دیکھی تھی۔" else "سب کچھ تقریباً ${NUMBERS[hour]} بجے ہوا۔"
    }

    /** « بس ایک مرغی », « تین مرغیاں », « تین غبارے ». */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String {
        val noun =
            when (topic) {
                Topic.POULETS -> if (n == 1) "مرغی" else "مرغیاں"
                Topic.POISSONS -> if (n == 1) "مچھلی" else "مچھلیاں"
                else -> if (n == 1) "غبارہ" else "غبارے"
            }
        return if (n == 1) "بس ایک $noun" else "${NUMBERS[n]} $noun"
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
                if (variant == 0) {
                    "پنجرے میں $it ${if (one) "بچی تھی" else "بچی تھیں"}۔"
                } else {
                    "میں نے پنجرے میں $it ${if (one) "گنی" else "گنیں"}۔"
                }
            Topic.POISSONS ->
                if (variant == 0) "ٹب میں $it ${if (one) "تھی" else "تھیں"}۔" else "میں نے ٹب میں $it ${if (one) "دیکھی" else "دیکھیں"}۔"
            else ->
                if (variant == 0) "دیوار پر $it ${if (one) "تھا" else "تھے"}۔" else "میں نے دیوار پر $it ${if (one) "گنا" else "گنے"}۔"
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "آسمان: ${if (night) "گھپ اندھیرا" else "دن کا اجالا"}، ${if (rain) "بارش ہو رہی ہے" else "موسم خشک ہے"}۔"

    override fun clock(hour: Int) = if (hour == 1) "گھڑی میں ایک بجا ہے۔" else "گھڑی میں ${NUMBERS[hour]} بجے ہیں۔"

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n).removePrefix("بس ")
        val be = if (n == 1) "ہے" else "ہیں"
        return when (topic) {
            Topic.POULETS -> "پنجرے میں $it $be۔"
            Topic.POISSONS -> "ٹب میں $it $be۔"
            else -> "دیوار پر $it $be۔"
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        val first = fill("%n %a [بولتا|بولتی] ہے", parts[0].first, parts[0].second)
        if (parts.size == 1) return "$first: تصویر میں وہ ڈھونڈو جو اس کی بات کو جھٹلائے۔"
        val rest = parts.drop(1).map { (who, about) -> "${name(who)} $about" }
        val list = (listOf(first) + rest.dropLast(1)).joinToString("، ") + " اور " + rest.last()
        return "$list: ہر بیان کو تصویر سے ملاؤ۔"
    }
}
