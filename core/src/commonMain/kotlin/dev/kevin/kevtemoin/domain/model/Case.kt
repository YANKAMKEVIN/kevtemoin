package dev.kevin.kevtemoin.domain.model

/** Un témoin : son nom, son genre, et la phrase qu'il dit (un fait affirmé, et sa tournure). */
data class Witness(
    val name: String,
    val gender: Gender,
    val claim: Fact,
    /** Tournure de la phrase (0 ou 1) : deux témoins ne parlent pas pareil. */
    val variant: Int = 0,
) {
    val initial: Char get() = name.first()
}

/**
 * Une affaire : la photo de la scène au moment des faits (le ciel, les objets, les gens) et les
 * témoins. Aucune réponse n'est stockée : c'est le moteur qui la déduit des faits visibles
 * (voir `Verifier`). Si [given], le détail qui cloche est montré d'office (leçon « désigner »).
 */
data class Case(
    val quarter: Quarter,
    val items: List<Item>,
    val witnesses: List<Witness>,
    val given: Boolean = false,
) {
    /** La personne qui incarne le témoin [witness] sur la photo. */
    fun personOf(witness: Int): Person? = items.firstOrNull { it is Person && it.witness == witness } as Person?
}
