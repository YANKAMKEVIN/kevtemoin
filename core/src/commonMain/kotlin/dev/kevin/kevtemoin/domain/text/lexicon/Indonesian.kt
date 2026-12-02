package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/** L'indonésien : ni genre ni pluriel ; les animaux se comptent avec « ekor » (« tiga ekor ayam »). */
internal object Indonesian : Lexicon() {
    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("Hari masih terang benderang.", "Waktu itu siang hari, semuanya kelihatan jelas."),
                    listOf("Hari sudah gelap gulita.", "Malam sudah turun sejak tadi."),
                ),
            Topic.METEO to
                listOf(
                    listOf("Tidak ada setetes hujan pun, semuanya kering.", "Cuacanya kering sekali."),
                    listOf("Hujan turun deras sekali.", "Hujannya deras, saya ingat betul."),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("Tokonya masih buka.", "Penjaga toko belum menutup tokonya."),
                    listOf("Tokonya sudah menurunkan rolling door.", "Rolling door toko itu sudah tertutup."),
                ),
            Topic.VITRE to
                listOf(
                    listOf("Kacanya utuh, tidak retak sedikit pun.", "Tidak ada yang menyentuh kacanya."),
                    listOf("Kacanya sudah pecah.", "Ada lubang di kacanya."),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("Lampunya mati.", "Lampunya tidak menyala."),
                    listOf("Lampunya menyala.", "Lampunya menerangi seluruh sudut."),
                ),
            Topic.THE to
                listOf(
                    listOf("Belum ada yang menuang teh.", "Gelas-gelas tehnya kosong."),
                    listOf("Tehnya baru saja dituang, masih panas.", "Gelas-gelas tehnya masih mengepul."),
                ),
            Topic.MOTO to
                listOf(
                    listOf("Tidak ada motor di sekitar situ.", "Tidak ada satu motor pun."),
                    listOf("Ada motor di situ, persis di depan.", "Saya melihat motor di depan."),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("Tidak ada seekor kambing pun di situ.", "Tidak ada kambing yang berkeliaran."),
                    listOf("Ada kambing berkeliaran di situ.", "Ada seekor kambing, saya melihatnya."),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("Saya tidak memakai apa-apa di kepala.", "Kepala saya tidak tertutup apa-apa."),
                    listOf("Saya memakai topi saya.", "Saya memakai topi, seperti biasa."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("Saya lupa membawa kacamata.", "Saya tidak memakai kacamata."),
                    listOf("Saya memakai kacamata, jadi saya melihat semuanya.", "Dengan kacamata di hidung, saya melihat semuanya."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("Tangan saya kosong.", "Saya tidak memegang apa-apa."),
                    listOf("Saya memegang keranjang, itu saja.", "Keranjang saya ada di tangan."),
                    listOf("Saya membawa tas di tangan.", "Saya membawa tas saya, tidak lebih."),
                    listOf("Saya memegang ponsel saya.", "Ponsel saya ada di tangan."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("Saya tidak memakai perban sama sekali.", "Kedua tangan saya baik-baik saja."),
                    listOf("Tangan saya diperban.", "Tangan saya terluka sehari sebelumnya."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("Saya tetap kering.", "Tidak ada setetes air pun di badan saya."),
                    listOf("Saya basah kuyup.", "Seluruh badan saya basah."),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n tidak memakai penutup kepala.", "%n tidak memakai apa-apa di kepala."),
                    listOf("%n memakai topi.", "Ada topi di kepala %n."),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n tidak berkacamata.", "%n tidak memakai kacamata."),
                    listOf("%n memakai kacamatanya.", "Kacamata %n bertengger di hidungnya."),
                ),
            Topic.MAINS to
                listOf(
                    listOf("Tangan %n kosong.", "%n tidak memegang apa-apa."),
                    listOf("%n memegang keranjang.", "%n membawa keranjang di tangan."),
                    listOf("%n membawa tas di tangan.", "%n menenteng tas."),
                    listOf("%n memegang ponselnya.", "Ponsel %n ada di tangannya."),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n tidak memakai perban sama sekali.", "Kedua tangan %n baik-baik saja."),
                    listOf("Tangan %n diperban.", "Ada perban di tangan %n."),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n tetap kering.", "Tidak ada setetes air pun di badan %n."),
                    listOf("%n basah kuyup.", "Seluruh badan %n basah."),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n tidak memakai topi.", "%n memakai topi."),
            Topic.LUNETTES to listOf("%n tidak memakai kacamata.", "%n memakai kacamata."),
            Topic.MAINS to listOf("Tangan %n kosong.", "%n memegang keranjang.", "%n memegang tas.", "%n memegang ponsel."),
            Topic.BANDAGE to listOf("%n tidak memakai perban.", "Tangan %n diperban."),
            Topic.MOUILLE to listOf("%n kering.", "%n basah kuyup."),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("Tokonya buka.", "Rolling door tokonya tertutup."),
            Topic.VITRE to listOf("Kacanya utuh.", "Kacanya pecah."),
            Topic.LAMPE to listOf("Lampunya mati.", "Lampunya menyala."),
            Topic.THE to listOf("Gelas-gelas tehnya kosong.", "Gelas-gelas tehnya mengepul."),
            Topic.MOTO to listOf("Tidak ada motor di sini.", "Ada motor di sini."),
            Topic.CHEVRE to listOf("Tidak ada kambing di sini.", "Ada kambing di sini."),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "jamnya",
            Topic.MOMENT to "terang atau gelapnya hari",
            Topic.METEO to "cuacanya",
            Topic.BOUTIQUE to "tokonya",
            Topic.VITRE to "kacanya",
            Topic.LAMPE to "lampunya",
            Topic.THE to "tehnya",
            Topic.POULETS to "ayam-ayamnya",
            Topic.POISSONS to "ikan-ikannya",
            Topic.BALLONS to "balon-balonnya",
            Topic.MOTO to "motor",
            Topic.CHEVRE to "kambing",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "topinya sendiri",
            Topic.LUNETTES to "kacamatanya sendiri",
            Topic.MAINS to "apa yang dipegangnya",
            Topic.BANDAGE to "perbannya sendiri",
            Topic.MOUILLE to "pakaiannya sendiri",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "topi %n",
            Topic.LUNETTES to "kacamata %n",
            Topic.MAINS to "tangan %n",
            Topic.BANDAGE to "perban %n",
            Topic.MOUILLE to "pakaian %n",
        )

    override val areas =
        mapOf(
            Zone.SKY to "Lihat ke arah langit: ada detail di sana yang membantah seorang saksi.",
            Zone.WALL to "Lihat ke arah dinding bangunan: ada detail di sana yang membantah seorang saksi.",
            Zone.PERSON to "Lihat ke arah orang-orang: ada detail di sana yang membantah seorang saksi.",
            Zone.GROUND to "Lihat ke arah tanah: ada detail di sana yang membantah seorang saksi.",
        )

    override val needDetail = "Bukti dulu: sentuh detail di foto yang janggal."
    override val passerby = "Orang kampung yang lewat: dia bukan saksi."
    override val nothingOn = "Tidak ada apa pun pada %n yang membantah sebuah kalimat."
    override val unmentioned = "Tidak ada saksi yang membicarakannya."
    override val found = "Ini tidak cocok dengan salah satu kalimat: siapa yang berbohong?"
    override val confirmed = "Persis seperti kata %n: tidak ada yang janggal di sini."
    override val cleared = "%n berkata jujur: detail ini membenarkannya. Baca lagi kalimat lainnya."
    override val clearedUnrelated = "%n berkata jujur: detail ini tidak mengatakan apa-apa tentang %a. Baca lagi kalimat lainnya."
    override val solved = "%n berbohong."
    override val compare = "Siapa yang membicarakan %a?"

    private val NUMBERS =
        listOf("", "satu", "dua", "tiga", "empat", "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh", "sebelas", "dua belas")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ) = if (variant == 0) {
        "Saat itu tepat jam ${NUMBERS[hour]}, saya melihat jam."
    } else {
        "Semuanya terjadi sekitar jam ${NUMBERS[hour]}."
    }

    /** « seekor ayam », « tiga ekor ikan », « dua balon ». */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String =
        when (topic) {
            Topic.POULETS -> if (n == 1) "cuma seekor ayam" else "${NUMBERS[n]} ekor ayam"
            Topic.POISSONS -> if (n == 1) "cuma seekor ikan" else "${NUMBERS[n]} ekor ikan"
            else -> if (n == 1) "cuma satu balon" else "${NUMBERS[n]} balon"
        }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "Di kandang tinggal $it." else "Saya menghitung $it di kandang."
            Topic.POISSONS -> if (variant == 0) "Di baskom ada $it." else "Saya melihat $it di baskom."
            else -> if (variant == 0) "Di dinding ada $it." else "Saya menghitung $it di dinding."
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "Langitnya: ${if (night) "gelap gulita" else "terang benderang"}, ${if (rain) "sedang hujan" else "cuaca kering"}."

    override fun clock(hour: Int) = "Jam dinding menunjukkan pukul ${NUMBERS[hour]}."

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n).removePrefix("cuma ")
        return when (topic) {
            Topic.POULETS -> "Di kandang ada $it."
            Topic.POISSONS -> "Di baskom ada $it."
            else -> "Di dinding ada $it."
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) {
            return fill("%n membicarakan %a: cari di foto apa yang membantahnya.", parts[0].first, parts[0].second)
        }
        val said = parts.mapIndexed { i, (who, about) -> "${name(who)} ${if (i == 0) "membicarakan " else ""}$about" }
        val list = if (said.size == 2) "${said[0]} dan ${said[1]}" else "${said.dropLast(1).joinToString(", ")}, dan ${said.last()}"
        return "$list: periksa setiap kalimat di foto."
    }
}
