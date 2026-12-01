package dev.kevin.kevtemoin.domain.text

import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Gender
import dev.kevin.kevtemoin.domain.model.Topic

/**
 * Les phrases des témoins, en français, tirées des faits. Chaque sujet a deux tournures. Dans les
 * modèles, « [m|f] » s'accorde au genre de la personne concernée, « %n » est son prénom, « %de »
 * devient « de Kofi » ou « d’Awa ».
 */
object Phrases {
    /** La phrase du témoin [w], telle qu'il la dit. */
    fun claim(
        case: Case,
        w: Int,
    ): String {
        val witness = case.witnesses[w]
        val f = witness.claim
        val v = witness.variant.coerceIn(0, 1)
        return when {
            !f.topic.personal -> scene(f)[v]
            f.person == w -> fill(Texts.SELF.getValue(f.topic)[f.value][v], witness.gender, witness.name)
            else -> case.witnesses[f.person].let { fill(Texts.OTHER.getValue(f.topic)[f.value][v], it.gender, it.name) }
        }
    }

    private fun scene(f: Fact): List<String> =
        when (f.topic) {
            Topic.HEURE -> listOf("Il était ${hour(f.value)} pile, j’ai regardé l’heure.", "Tout s’est passé vers ${hour(f.value)}, pas plus tard.")
            Topic.POULETS -> count(f.value, "poulet").let { listOf("Il restait $it dans la cage.", "J’ai compté $it dans la cage.") }
            Topic.POISSONS -> count(f.value, "poisson").let { listOf("Il y avait $it dans la bassine.", "J’ai vu $it dans la bassine.") }
            Topic.BALLONS -> count(f.value, "ballon").let { listOf("Il y avait $it au mur.", "J’ai compté $it au mur.") }
            else -> Texts.SCENE.getValue(f.topic)[f.value]
        }

    fun hour(h: Int): String = if (h == 1) "1 heure" else "$h heures"

    private val NUMBERS = listOf("aucun", "un seul", "deux", "trois", "quatre", "cinq", "six", "sept")

    /** « trois poulets », « un seul poulet ». */
    fun count(
        n: Int,
        noun: String,
    ): String = "${NUMBERS.getOrElse(n) { "$n" }} $noun${if (n > 1) "s" else ""}"

    /** « de Kofi », « d’Awa ». */
    fun de(name: String): String = if (name.firstOrNull()?.uppercaseChar()?.let { it in VOWELS } == true) "d’$name" else "de $name"

    private const val VOWELS = "AEIOUÉÈÊÂÎÏÔH"
    private val AGREEMENT = Regex("""\[([^|\]]*)\|([^\]]*)\]""")

    /** Remplit un modèle : accords « [m|f] », prénom « %n », « %de ». */
    fun fill(
        template: String,
        gender: Gender,
        name: String = "",
    ): String =
        AGREEMENT
            .replace(template) { if (gender == Gender.F) it.groupValues[2] else it.groupValues[1] }
            .replace("%de", de(name))
            .replace("%n", name)
}
