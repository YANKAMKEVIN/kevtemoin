package dev.kevin.kevtemoin.domain.campaign

/**
 * Graines des affaires 5 à 60, choisies par `outils/ChoisirGraines` puis figées : chaque affaire suit
 * la courbe de difficulté et ne répète pas le sujet du mensonge de la précédente.
 */
internal object Seeds {
    fun of(number: Int): Long = number * BASE + OFFSETS.getOrElse(number - 1) { 0 }

    const val BASE = 1_000L

    /** Décalage retenu pour chaque affaire (les quatre premières sont faites main), dix par ligne. */
    private val OFFSETS: List<Int> =
        listOf(
            "0 0 0 0 1 20 0 1 8 0",
            "8 0 1 1 2 64 0 0 0 1",
            "4 0 1 0 0 2 3 0 9 8",
            "21 3 0 0 0 2 0 1 0 0",
            "4 1 2 3 2 0 1 0 4 1",
            "9 0 1 3 3 4 12 0 1 0",
        ).flatMap { row -> row.split(' ').map(String::toInt) }
}
