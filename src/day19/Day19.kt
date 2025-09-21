package day19

import Assert.Companion.assertThat

class Day19 {

    private val testInput = InputReader.readInput(19, test = true).map {
        it.split("").drop(1).dropLast(1).toMutableList()
    }.let {
        val maxWidth = it.maxOf { it.size }
        it.forEach {
            while (it.size < maxWidth) {
                it.add(" ")
            }
        }
        it
    }
    private val input = InputReader.readInput(19, test = false)
        .map { it.split("").drop(1).dropLast(1).toMutableList() }
        .let {
            val maxWidth = it.maxOf { it.size }
            it.forEach {
                while (it.size < maxWidth) {
                    it.add(" ")
                }
            }
            it
        }

    fun solve1() {
        assertThat(followPath(testInput).first).isEqualTo("ABCDEF")
        println("Test 1 passed. Calculating real input...")
        println(followPath(input).first)
    }

    private fun followPath(input: List<List<String>>): Pair<String, Int> {
        val sb = StringBuilder()
        var steps = 1

        var current = Pair(input[0].indexOf("|"), 0)
        var heading = Heading.S
        while (true) {
            current += heading
            when (val char = input[current.second][current.first]) {
                "+" -> {
                    val nextHeadings = heading.rotate()
                    val potentialNext = current + nextHeadings.first

                    if (potentialNext.second !in 0..<input.size || potentialNext.first !in 0..<input[0].size) {
                        heading = nextHeadings.second
                    } else if (input[potentialNext.second][potentialNext.first] == " ") {
                        heading = nextHeadings.second
                    } else {
                        heading = nextHeadings.first
                    }
                }
                in "A".."Z" -> {
                    sb.append(char)
                }
                " " -> {
                    break
                }
            }
            steps++
        }
        return Pair(sb.toString(), steps)
    }

    enum class Heading {
        N, E, W, S;

        fun vector(): Pair<Int, Int> {
            return when (this) {
                N -> Pair(0, -1)
                E -> Pair(1, 0)
                W -> Pair(-1, 0)
                S -> Pair(0, 1)
            }
        }

        fun rotate(): Pair<Heading, Heading> {
            return when (this) {
                N, S -> Pair(W, E)
                W, E -> Pair(N, S)
            }
        }
    }

    fun solve2() {
        assertThat(followPath(testInput).second).isEqualTo(38)
        println("Test 2 passed. Calculating real input...")
        println(followPath(input).second)
    }
}

private operator fun Pair<Int, Int>.plus(heading: Day19.Heading): Pair<Int, Int> {
    return Pair(this.first + heading.vector().first, this.second + heading.vector().second)
}
