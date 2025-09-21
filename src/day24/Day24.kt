package day24

import Assert.Companion.assertThat
import kotlin.math.max

class Day24 {
    private val testInput =
        InputReader.readInput(24, test = true).map { it.split("/") }.map { it[0].toInt() to it[1].toInt() }.toSet()

    private val input =
        InputReader.readInput(24, test = false).map { it.split("/") }.map { it[0].toInt() to it[1].toInt() }.toSet()
    fun solve1() {
        assertThat(calculateStrength(testInput)).isEqualTo(31)
        println("Test 1 passed. Calculating real input...")
        println(calculateStrength(input))
    }

    private fun calculateStrength(pairs: Set<Pair<Int, Int>>, chainSoFar: List<Pair<Int, Int>> = emptyList()): Int {
        val previousPair = chainSoFar.lastOrNull() ?: Pair(0,0)

        val regularMatches = pairs.filter { it.first == previousPair.second }.maxOfOrNull { calculateStrength(pairs - it, chainSoFar + it) } ?: -1
        val reverseMatches = pairs.filter { it.second == previousPair.second }.maxOfOrNull { calculateStrength(pairs - it, chainSoFar + it.flip()) } ?: -1

        if (regularMatches == -1 && reverseMatches == -1) {
            return chainSoFar.sumOf { it.first + it.second }
        }

        return max(regularMatches, reverseMatches)
    }

    fun solve2() {
        assertThat(calculateLengthAndStrength(testInput).second).isEqualTo(19)
        println("Test 2 passed. Calculating real input...")
        println(calculateLengthAndStrength(input).second)
    }

    private fun calculateLengthAndStrength(
        pairs: Set<Pair<Int, Int>>,
        chainSoFar: List<Pair<Int, Int>> = emptyList(),
        length: Int = 0,
    ): Pair<Int, Int> {
        val previousPair = chainSoFar.lastOrNull() ?: Pair(0,0)
        val nullPair = Pair(-1, -1)

        val regularMatches = pairs.filter { it.first == previousPair.second }
            .map { calculateLengthAndStrength(pairs - it, chainSoFar + it, length + 1) }
            .sortedWith(this::pairComparator)
            .lastOrNull() ?: nullPair
        val reverseMatches = pairs.filter { it.second == previousPair.second }
            .map { calculateLengthAndStrength(pairs - it, chainSoFar + it.flip(), length + 1) }
            .sortedWith(this::pairComparator)
            .lastOrNull() ?: nullPair

        if (regularMatches == nullPair && reverseMatches == nullPair) {
            return Pair(length, chainSoFar.sumOf { it.first + it.second })
        }

        return max(regularMatches, reverseMatches)
    }

    private fun pairComparator(p1: Pair<Int, Int>, p2: Pair<Int, Int>): Int {
        return if (p1.first != p2.first) {
            p1.first - p2.first
        } else {
            p1.second - p2.second
        }
    }

    private fun max(p1: Pair<Int, Int>, p2: Pair<Int, Int>): Pair<Int, Int> {
        return if (p1.first > p2.first) {
            p1
        } else if (p2.first > p1.first) {
            p2
        } else if (p1.second > p2.second) {
            p1
        } else if (p2.second > p1.second) {
            p2
        } else {
            // ok both components are equal. will select one by random. (random generator said 1 so we return p1)
            p1
        }
    }
}

private fun Pair<Int, Int>.flip(): Pair<Int, Int> =  Pair(this.second, this.first)