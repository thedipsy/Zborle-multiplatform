package mk.ukim.finki.zborle.game.utils

/**
 * Shuffles a list of words in a deterministic order using a fixed seed.
 *
 * Uses the Fisher-Yates shuffle algorithm with a seeded
 * pseudo-random number generator to ensure the same input list
 * and seed always produce the same shuffled order.
 *
 * Does not modify the original list.
 *
 * @receiver List of words to shuffle.
 * @param seed Seed used to generate the deterministic shuffle order.
 * @return A new list containing the words in a deterministically shuffled order.
 */
fun List<String>.deterministicShuffle(seed: Long): List<String> {
    val result = toMutableList()
    var state = seed

    for (i in result.lastIndex downTo 1) {
        state = (state * 1664525L + 1013904223L) and 0xFFFFFFFFL

        val j = (state % (i + 1)).toInt()

        val temp = result[i]
        result[i] = result[j]
        result[j] = temp
    }

    return result
}