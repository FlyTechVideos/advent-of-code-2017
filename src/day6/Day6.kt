package day6

import Assert.Companion.assertThat

class Day6 {

    private val testInput = InputReader.readInput(6, test = true)[0].split("\\s+".toRegex()).map { it.toInt() }
    private val input = InputReader.readInput(6, test = false)[0].split("\\s+".toRegex()).map { it.toInt() }

    fun solve1() {
        assertThat(countRedistributionCycles(testInput)).isEqualTo(5)
        println("Test 1 passed. Calculating real input...")
        println(countRedistributionCycles(input))
    }

    private fun countRedistributionCycles(input: List<Int>): Int {
        val seenCycles = mutableSetOf<List<Int>>()
        val banks = input.toMutableList()
        var cycles = 0
        while (banks !in seenCycles) {
            seenCycles.add(banks.toList())
            val maxIndex = banks.indices.maxByOrNull { banks[it] } ?: 0
            var blocks = banks[maxIndex]
            banks[maxIndex] = 0
            var index = (maxIndex + 1) % banks.size
            while (blocks > 0) {
                banks[index] += 1
                blocks -= 1
                index = (index + 1) % banks.size
            }
            cycles++
        }
        return cycles
    }

    fun solve2() {
        assertThat(countRedistributionCycles2(testInput)).isEqualTo(4)
        println("Test 2 passed. Calculating real input...")
        println(countRedistributionCycles2(input))
    }

    private fun countRedistributionCycles2(input: List<Int>): Int {
        val seenCycles = mutableSetOf<List<Int>>()
        val banks = input.toMutableList()
        var firstSeenCycles = -1
        var cycles = 0
        while (banks !in seenCycles || firstSeenCycles == -1) {
            if (banks in seenCycles) {
                firstSeenCycles = cycles
                seenCycles.clear()
            }
            seenCycles.add(banks.toList())
            val maxIndex = banks.indices.maxByOrNull { banks[it] } ?: 0
            var blocks = banks[maxIndex]
            banks[maxIndex] = 0
            var index = (maxIndex + 1) % banks.size
            while (blocks > 0) {
                banks[index] += 1
                blocks -= 1
                index = (index + 1) % banks.size
            }
            cycles++
        }
        return cycles - firstSeenCycles
    }
}
