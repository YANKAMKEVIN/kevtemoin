package dev.kevin.kevtemoin.domain.generator

import dev.kevin.kevtemoin.domain.model.Case
import dev.kevin.kevtemoin.domain.model.Fact
import dev.kevin.kevtemoin.domain.model.Item
import dev.kevin.kevtemoin.domain.model.Quarter
import dev.kevin.kevtemoin.domain.model.Sky
import dev.kevin.kevtemoin.domain.model.Witness
import dev.kevin.kevtemoin.domain.model.Zone
import dev.kevin.kevtemoin.domain.solver.Verdict
import dev.kevin.kevtemoin.domain.solver.Verifier
import dev.kevin.kit.random.Mulberry32

/**
 * Réglages d'une affaire générée.
 *  - [walls], [grounds] : objets sur les façades et au sol (0 à 4 chacun) ;
 *  - [lies] : familles dont peut être fait le mensonge ; [unlocked] : familles permises aux vérités ;
 *  - [confirm] : chance qu'une phrase honnête soit vérifiable sur la photo (fausse piste à écarter) ;
 *  - [subtle] : l'heure ou la quantité ne ment que d'un cran.
 */
data class GenParams(
    val quarter: Quarter,
    val walls: Int,
    val grounds: Int,
    val witnesses: Int = 3,
    val passerby: Boolean = false,
    val lies: Set<LieKind> = setOf(LieKind.SCENE),
    val unlocked: Set<LieKind> = setOf(LieKind.SCENE),
    val confirm: Double = 0.5,
    val subtle: Boolean = false,
)

/**
 * Le générateur d'affaires : il compose une photo cohérente (ciel, objets, gens), choisit un menteur et
 * un mensonge que la photo dément, puis des vérités ; chaque affaire est jugée par [Verifier] avant
 * d'être rendue. Même graine, même affaire, sur toutes les plateformes.
 */
object CaseGenerator {
    private const val ATTEMPTS = 200

    fun generate(
        p: GenParams,
        seed: Long,
    ): Case {
        val rng = Mulberry32(seed)
        repeat(ATTEMPTS) {
            attempt(p, rng)?.let { return it }
        }
        error("Aucune affaire valable pour $p (graine $seed)")
    }

    private fun attempt(
        p: GenParams,
        rng: Mulberry32,
    ): Case? {
        val items = scene(p, rng)
        val names = Cast.names(p.witnesses, rng)
        val liar = rng.nextInt(p.witnesses)
        val lie = pickLie(p, items, liar, rng) ?: return null
        val claims = MutableList<Fact?>(p.witnesses) { null }
        claims[liar] = lie
        for (w in 0 until p.witnesses) {
            if (w == liar) continue
            claims[w] = honest(p, items, w, claims.filterNotNull(), rng) ?: return null
        }
        val said = claims.map { checkNotNull(it) }
        val witnesses = names.indices.map { w -> Witness(names[w].first, names[w].second, said[w], rng.nextInt(2)) }
        val case = Case(p.quarter, items, witnesses)
        val verdict = Verifier.verify(case)
        return case.takeIf { verdict is Verdict.Unique && verdict.liar == liar }
    }

    /** La photo : le ciel, puis les objets du quartier sur les façades et au sol, puis les gens. */
    private fun scene(
        p: GenParams,
        rng: Mulberry32,
    ): List<Item> {
        val night = rng.next() < Catalog.nightChance(p.quarter)
        val rain = rng.next() < RAIN
        val items = ArrayList<Item>()
        items += Sky(night, rain, Layout.SKY)
        val counted = LieKind.COUNT in p.unlocked
        val kinds = shuffle(Catalog.kinds(p.quarter).filter { counted || !it.counted }, rng)
        for ((zone, wanted) in listOf(Zone.WALL to p.walls, Zone.GROUND to p.grounds)) {
            val slots = Layout.slots(zone, rng)
            kinds
                .filter { it.zone == zone }
                .take(minOf(wanted, Layout.SLOTS))
                .forEachIndexed { i, kind -> items += Catalog.make(kind, slots[i], night, rng) }
        }
        val wet =
            if (rain) {
                WET_IN_RAIN
            } else if (p.quarter == Quarter.PORT) {
                WET_AT_PORT
            } else {
                0.0
            }
        val spots = Layout.slots(Zone.PERSON, rng)
        for (w in 0 until p.witnesses) items += Cast.person(w, spots[w], wet, rng)
        if (p.passerby && p.witnesses < Layout.SLOTS) items += Cast.passerby(spots[p.witnesses], rng)
        return items
    }

    /** Le mensonge : un fait visible de la famille tirée, dont on change la valeur. */
    private fun pickLie(
        p: GenParams,
        items: List<Item>,
        liar: Int,
        rng: Mulberry32,
    ): Fact? {
        val kinds = p.lies.filter { Claims.visible(items, liar, setOf(it)).isNotEmpty() }
        val kind = kinds.sortedBy { it.ordinal }.randomOf(rng) ?: return null
        val truth = Claims.visible(items, liar, setOf(kind)).randomOf(rng) ?: return null
        return Claims.lie(truth, p.subtle, rng)
    }

    /** Une vérité pour le témoin [w] : vérifiable sur la photo (fausse piste) ou invérifiable. */
    private fun honest(
        p: GenParams,
        items: List<Item>,
        w: Int,
        used: List<Fact>,
        rng: Mulberry32,
    ): Fact? {
        val free = Claims.visible(items, w, p.unlocked).filter { f -> used.none { it.sameSubject(f) } }
        val confirmed = rng.next() < p.confirm
        return if (confirmed) {
            free.randomOf(rng) ?: Claims.unseen(items, used, rng)
        } else {
            Claims.unseen(items, used, rng) ?: free.randomOf(rng)
        }
    }

    private const val RAIN = 0.3
    private const val WET_IN_RAIN = 0.5
    private const val WET_AT_PORT = 0.15
}
