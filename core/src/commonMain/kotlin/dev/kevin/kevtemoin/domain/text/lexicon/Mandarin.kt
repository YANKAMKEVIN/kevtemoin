package dev.kevin.kevtemoin.domain.text.lexicon

import dev.kevin.kevtemoin.domain.model.Topic
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.text.Who

/** Le mandarin (simplifié) : ni genre ni pluriel, classificateurs (« 三只鸡 », « 三条鱼 »), phrases collées. */
internal object Mandarin : Lexicon() {
    override val gap = ""

    override val names =
        mapOf(
            "Awa" to "阿娃",
            "Kofi" to "科菲",
            "Fatou" to "法图",
            "Moussa" to "穆萨",
            "Binta" to "宾塔",
            "Ibrahim" to "易卜拉欣",
            "Esi" to "艾丝",
            "Yao" to "亚奥",
            "Ngozi" to "恩戈齐",
            "Chidi" to "奇迪",
            "Rokia" to "罗基娅",
            "Seydou" to "塞杜",
            "Coumba" to "昆巴",
            "Landry" to "朗德里",
            "Habiba" to "哈比芭",
            "Thierno" to "蒂尔诺",
            "Mariam" to "玛丽亚姆",
            "Patrice" to "帕特里斯",
            "Djeneba" to "杰内巴",
            "Ousmane" to "乌斯曼",
            "Grâce" to "格蕾丝",
            "Bakary" to "巴卡里",
            "Adjoa" to "阿乔娅",
            "Hervé" to "埃尔韦",
            "Kadi" to "卡迪",
            "Issa" to "伊萨",
            "Salimata" to "萨利玛塔",
            "Wilfried" to "威尔弗里德",
        )

    override val place =
        mapOf(
            Topic.MOMENT to
                listOf(
                    listOf("当时天还大亮着。", "那会儿是大白天，看得清清楚楚。"),
                    listOf("天已经黑透了。", "天黑了有一阵子了。"),
                ),
            Topic.METEO to
                listOf(
                    listOf("一滴雨都没有，到处都是干的。", "天气很干爽。"),
                    listOf("雨下得特别大。", "雨下得很猛，我记得很清楚。"),
                ),
            Topic.BOUTIQUE to
                listOf(
                    listOf("店铺还开着。", "店主还没关门。"),
                    listOf("店铺已经拉下了卷帘门。", "店铺的卷帘门是关着的。"),
                ),
            Topic.VITRE to
                listOf(
                    listOf("玻璃完好无损，一道裂缝都没有。", "没人碰过那块玻璃。"),
                    listOf("玻璃已经碎了。", "玻璃上有个洞。"),
                ),
            Topic.LAMPE to
                listOf(
                    listOf("灯是灭的。", "灯没有亮。"),
                    listOf("灯是亮着的。", "灯把整个角落都照亮了。"),
                ),
            Topic.THE to
                listOf(
                    listOf("还没人倒茶。", "茶杯都是空的。"),
                    listOf("茶刚倒好，热乎乎的。", "茶杯还冒着热气。"),
                ),
            Topic.MOTO to
                listOf(
                    listOf("附近一辆摩托车都没有。", "那里连一辆摩托车也没有。"),
                    listOf("那里有一辆摩托车，就在正前面。", "我看到前面有一辆摩托车。"),
                ),
            Topic.CHEVRE to
                listOf(
                    listOf("附近一只山羊都没有。", "没有山羊在那儿转悠。"),
                    listOf("有一只山羊在那儿转悠。", "那儿有一只山羊，我看见了。"),
                ),
        )

    override val own =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("我头上什么都没戴。", "我没戴帽子。"),
                    listOf("我戴着我的帽子。", "我戴着帽子，跟平常一样。"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("我忘了戴眼镜。", "我没戴眼镜。"),
                    listOf("我戴着眼镜，全都看见了。", "眼镜架在鼻梁上，我看得一清二楚。"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("我两手空空。", "我手里什么都没拿。"),
                    listOf("我拎着一个篮子，就这样。", "我手里提着我的篮子。"),
                    listOf("我手里拿着一个包。", "我拎着我的包，别的什么都没有。"),
                    listOf("我手里拿着手机。", "我正握着我的手机。"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("我身上没有任何绷带。", "我的两只手都好好的。"),
                    listOf("我的手缠着绷带。", "前一天我把手弄伤了。"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("我身上干干的。", "我身上一滴水都没有。"),
                    listOf("我浑身湿透了。", "我全身都湿了。"),
                ),
        )

    override val other =
        mapOf(
            Topic.CHAPEAU to
                listOf(
                    listOf("%n没戴帽子。", "%n头上什么都没戴。"),
                    listOf("%n戴着帽子。", "%n头上有顶帽子。"),
                ),
            Topic.LUNETTES to
                listOf(
                    listOf("%n没戴眼镜。", "%n鼻梁上没有眼镜。"),
                    listOf("%n戴着眼镜。", "%n鼻梁上架着眼镜。"),
                ),
            Topic.MAINS to
                listOf(
                    listOf("%n两手空空。", "%n手里什么都没拿。"),
                    listOf("%n拎着一个篮子。", "%n手里提着一个篮子。"),
                    listOf("%n手里拿着一个包。", "%n拎着一个包。"),
                    listOf("%n手里拿着手机。", "%n正握着手机。"),
                ),
            Topic.BANDAGE to
                listOf(
                    listOf("%n没缠任何绷带。", "%n的手好好的。"),
                    listOf("%n的手缠着绷带。", "%n手上有绷带。"),
                ),
            Topic.MOUILLE to
                listOf(
                    listOf("%n身上干干的。", "%n身上一滴水都没有。"),
                    listOf("%n浑身湿透了。", "%n全身都湿了。"),
                ),
        )

    override val looks =
        mapOf(
            Topic.CHAPEAU to listOf("%n没戴帽子。", "%n戴着帽子。"),
            Topic.LUNETTES to listOf("%n没戴眼镜。", "%n戴着眼镜。"),
            Topic.MAINS to listOf("%n两手空空。", "%n拎着篮子。", "%n拿着包。", "%n拿着手机。"),
            Topic.BANDAGE to listOf("%n没有缠绷带。", "%n的手缠着绷带。"),
            Topic.MOUILLE to listOf("%n身上是干的。", "%n浑身湿透了。"),
        )

    override val things =
        mapOf(
            Topic.BOUTIQUE to listOf("店铺开着门。", "店铺拉下了卷帘门。"),
            Topic.VITRE to listOf("玻璃完好无损。", "玻璃碎了。"),
            Topic.LAMPE to listOf("灯灭着。", "灯亮着。"),
            Topic.THE to listOf("茶杯是空的。", "茶杯冒着热气。"),
            Topic.MOTO to listOf("这里没有摩托车。", "这里有一辆摩托车。"),
            Topic.CHEVRE to listOf("这里没有山羊。", "这里有一只山羊。"),
        )

    override val aboutPlace =
        mapOf(
            Topic.HEURE to "时间",
            Topic.MOMENT to "天色",
            Topic.METEO to "天气",
            Topic.BOUTIQUE to "店铺",
            Topic.VITRE to "玻璃",
            Topic.LAMPE to "灯",
            Topic.THE to "茶",
            Topic.POULETS to "鸡",
            Topic.POISSONS to "鱼",
            Topic.BALLONS to "气球",
            Topic.MOTO to "摩托车",
            Topic.CHEVRE to "山羊",
        )

    override val aboutOwn =
        mapOf(
            Topic.CHAPEAU to "自己的帽子",
            Topic.LUNETTES to "自己的眼镜",
            Topic.MAINS to "自己手里拿的东西",
            Topic.BANDAGE to "自己的绷带",
            Topic.MOUILLE to "自己的衣服",
        )

    override val aboutOther =
        mapOf(
            Topic.CHAPEAU to "%n的帽子",
            Topic.LUNETTES to "%n的眼镜",
            Topic.MAINS to "%n的手",
            Topic.BANDAGE to "%n的绷带",
            Topic.MOUILLE to "%n的衣服",
        )

    override val areas =
        mapOf(
            Zone.SKY to "看看天空：那里有个细节和一位证人的话对不上。",
            Zone.WALL to "看看房子的墙面：那里有个细节和一位证人的话对不上。",
            Zone.PERSON to "看看人群：那里有个细节和一位证人的话对不上。",
            Zone.GROUND to "看看地面：那里有个细节和一位证人的话对不上。",
        )

    override val needDetail = "先找证据：在照片上点出不对劲的细节。"
    override val passerby = "只是街坊里的路人：不是证人。"
    override val nothingOn = "%n身上没有任何地方和证词矛盾。"
    override val unmentioned = "没有证人提到它。"
    override val found = "这和其中一句证词对不上：谁在说谎？"
    override val confirmed = "正如%n所说：这里没问题。"
    override val cleared = "%n说的是实话：这个细节证明[他|她]没错。再读读其他证词。"
    override val clearedUnrelated = "%n说的是实话：这个细节和%a无关。再读读其他证词。"
    override val solved = "%n说谎了。"
    override val compare = "谁提到了%a？"

    private val NUMBERS = listOf("", "一", "两", "三", "四", "五", "六", "七", "八", "九", "十", "十一", "十二")

    override fun saysHour(
        hour: Int,
        variant: Int,
    ) = if (variant == 0) "当时正好${NUMBERS[hour]}点整，我看了时间。" else "事情发生在${NUMBERS[hour]}点左右。"

    /** « 三只鸡 », « 三条鱼 », « 三个气球 ». */
    private fun amount(
        topic: Topic,
        n: Int,
    ): String =
        when (topic) {
            Topic.POULETS -> "${NUMBERS[n]}只鸡"
            Topic.POISSONS -> "${NUMBERS[n]}条鱼"
            else -> "${NUMBERS[n]}个气球"
        }

    override fun saysCount(
        topic: Topic,
        n: Int,
        variant: Int,
    ): String {
        val it = amount(topic, n)
        val only = if (n == 1) "只有" else "有"
        return when (topic) {
            Topic.POULETS -> if (variant == 0) "笼子里只剩${it}了。" else "我数过，笼子里${only}$it。"
            Topic.POISSONS -> if (variant == 0) "盆里${only}$it。" else "我看见盆里${only}$it。"
            else -> if (variant == 0) "墙上${only}$it。" else "我数过，墙上${only}$it。"
        }
    }

    override fun sky(
        night: Boolean,
        rain: Boolean,
    ) = "天空：${if (night) "天黑透了" else "大白天"}，${if (rain) "下着雨" else "没下雨"}。"

    override fun clock(hour: Int) = "时钟指向${NUMBERS[hour]}点。"

    override fun count(
        topic: Topic,
        n: Int,
    ): String {
        val it = amount(topic, n)
        return when (topic) {
            Topic.POULETS -> "笼子里有$it。"
            Topic.POISSONS -> "盆里有$it。"
            else -> "墙上有$it。"
        }
    }

    override fun method(parts: List<Pair<Who, String>>): String {
        if (parts.size == 1) {
            return fill("%n说的是%a：在照片上找出和[他|她]的话矛盾的地方。", parts[0].first, parts[0].second)
        }
        val said = parts.joinToString("，") { (who, about) -> "${name(who)}说的是$about" }
        return "$said：对照照片逐句核对。"
    }
}
