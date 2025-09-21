package day15

import Assert.Companion.assertThat

class Day15 {

    private val testInput = InputReader.readInput(15, split = false, test = true)[0].let { parse(it) }
    private val input = InputReader.readInput(15, split = false, test = false)[0].let { parse(it) }


    private fun parse(it: String): Pair<Int, Int> {
        val lines = it.lines()
        return Pair(
            lines[0].substringAfterLast(" ").toInt(),
            lines[1].substringAfterLast(" ").toInt()
        )
    }

    fun solve1() {
        assertThat(calculateJudgeFinalCount1(testInput)).isEqualTo(588)
        println("Test 1 passed. Calculating real input...")
        println(calculateJudgeFinalCount1(input))
    }

    private fun calculateJudgeFinalCount1(input: Pair<Int, Int>): Int {
        val factorA = 16807
        val factorB = 48271
        val divisor = 2147483647
        val mask = 0xFFFF

        var a = input.first
        var b = input.second
        var count = 0

        repeat(40_000_000) {
            a = (a.toLong() * factorA % divisor).toInt()
            b = (b.toLong() * factorB % divisor).toInt()

            if ((a and mask) == (b and mask)) {
                count++
            }
        }

        return count
    }

    fun solve2() {
        assertThat(calculateJudgeFinalCount2(testInput)).isEqualTo(309)
        println("Test 2 passed. Calculating real input...")
        println(calculateJudgeFinalCount2(input))
    }

    private fun calculateJudgeFinalCount2(input: Pair<Int, Int>): Int {
        val factorA = 16807
        val factorB = 48271
        val divisor = 2147483647
        val mask = 0xFFFF

        var a = input.first
        var b = input.second
        var count = 0

        repeat(5_000_000) {
            a = (a.toLong() * factorA % divisor).toInt()
            while (a % 4 != 0) {
                a = (a.toLong() * factorA % divisor).toInt()
            }

            b = (b.toLong() * factorB % divisor).toInt()
            while (b % 8 != 0) {
                b = (b.toLong() * factorB % divisor).toInt()
            }

            if ((a and mask) == (b and mask)) {
                count++
            }
        }

        return count
    }
}
