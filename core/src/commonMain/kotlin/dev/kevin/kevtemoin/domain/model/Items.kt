package dev.kevin.kevtemoin.domain.model

/**
 * Rectangle dans le repère de la scène ([Scene.SIZE] x [Scene.SIZE], y vers le bas), donné par son centre.
 * C'est à la fois la place du dessin et la cible tactile.
 */
data class Box(
    val x: Float,
    val y: Float,
    val w: Float,
    val h: Float,
) {
    val left: Float get() = x - w / 2
    val right: Float get() = x + w / 2
    val top: Float get() = y - h / 2
    val bottom: Float get() = y + h / 2

    fun contains(
        px: Float,
        py: Float,
    ): Boolean = px >= left && px <= right && py >= top && py <= bottom

    fun overlaps(o: Box): Boolean = left < o.right && o.left < right && top < o.bottom && o.top < bottom
}

object Scene {
    /** Côté de la scène, en unités. */
    const val SIZE = 100f
}

/** Étage de la scène où se pose un objet. */
enum class Zone { SKY, WALL, PERSON, GROUND }

/** Apparence d'une personne (n'entre dans aucun fait : seulement le dessin). */
data class Look(
    /** Teinte de peau (0..3). */
    val skin: Int,
    /** Couleur du pagne (0..5). */
    val outfit: Int,
    /** Motif du pagne (0..3) : rayures, pois, zigzags, losanges. */
    val pattern: Int,
    /** Coiffure (0..2) quand la tête est nue ; forme du chapeau sinon. */
    val style: Int,
)

/** Un élément visible de la scène : il se dessine, se touche, et montre des faits. */
sealed interface Item {
    val box: Box
    val zone: Zone

    /** Les faits que cet élément rend visibles. */
    fun reveals(): List<Fact>
}

/** Le ciel : il montre le moment (jour, nuit) et le temps (sec, pluie). Toujours présent, tout en haut. */
data class Sky(
    val night: Boolean,
    val rain: Boolean,
    override val box: Box,
) : Item {
    override val zone get() = Zone.SKY

    override fun reveals() = listOf(Fact(Topic.MOMENT, night.bit), Fact(Topic.METEO, rain.bit))
}

data class Clock(
    val hour: Int,
    override val box: Box,
) : Item {
    override val zone get() = Zone.WALL

    override fun reveals() = listOf(Fact(Topic.HEURE, hour))
}

data class Shop(
    val closed: Boolean,
    override val box: Box,
) : Item {
    override val zone get() = Zone.WALL

    override fun reveals() = listOf(Fact(Topic.BOUTIQUE, closed.bit))
}

data class Window(
    val broken: Boolean,
    override val box: Box,
) : Item {
    override val zone get() = Zone.WALL

    override fun reveals() = listOf(Fact(Topic.VITRE, broken.bit))
}

data class Lamp(
    val lit: Boolean,
    override val box: Box,
) : Item {
    override val zone get() = Zone.WALL

    override fun reveals() = listOf(Fact(Topic.LAMPE, lit.bit))
}

/** Guirlande de ballons accrochée au mur. */
data class Balloons(
    val count: Int,
    override val box: Box,
) : Item {
    override val zone get() = Zone.WALL

    override fun reveals() = listOf(Fact(Topic.BALLONS, count))
}

/** Plateau de thé : verres fumants s'il vient d'être servi. */
data class TeaTray(
    val served: Boolean,
    override val box: Box,
) : Item {
    override val zone get() = Zone.GROUND

    override fun reveals() = listOf(Fact(Topic.THE, served.bit))
}

/** Cage de poulets. */
data class Cage(
    val count: Int,
    override val box: Box,
) : Item {
    override val zone get() = Zone.GROUND

    override fun reveals() = listOf(Fact(Topic.POULETS, count))
}

/** Bassine de poissons. */
data class FishBasin(
    val count: Int,
    override val box: Box,
) : Item {
    override val zone get() = Zone.GROUND

    override fun reveals() = listOf(Fact(Topic.POISSONS, count))
}

data class Moto(
    override val box: Box,
) : Item {
    override val zone get() = Zone.GROUND

    override fun reveals() = listOf(Fact(Topic.MOTO, Facts.YES))
}

data class Goat(
    override val box: Box,
) : Item {
    override val zone get() = Zone.GROUND

    override fun reveals() = listOf(Fact(Topic.CHEVRE, Facts.YES))
}

/**
 * Une personne sur la photo. [witness] est le numéro du témoin qu'elle est, ou [Facts.NOBODY] pour un
 * passant (ses habits ne comptent pour aucune phrase).
 */
data class Person(
    val witness: Int,
    val look: Look,
    val hat: Boolean,
    val glasses: Boolean,
    val held: Held,
    val bandage: Boolean,
    val wet: Boolean,
    override val box: Box,
) : Item {
    override val zone get() = Zone.PERSON

    override fun reveals(): List<Fact> =
        if (witness == Facts.NOBODY) {
            emptyList()
        } else {
            listOf(
                Fact(Topic.CHAPEAU, hat.bit, witness),
                Fact(Topic.LUNETTES, glasses.bit, witness),
                Fact(Topic.MAINS, held.ordinal, witness),
                Fact(Topic.BANDAGE, bandage.bit, witness),
                Fact(Topic.MOUILLE, wet.bit, witness),
            )
        }
}

private val Boolean.bit: Int get() = if (this) Facts.YES else Facts.NO
