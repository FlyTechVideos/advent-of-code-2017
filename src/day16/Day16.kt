package day16

import Assert.Companion.assertThat
import InputReader

class Day16 {

    private val testInput = InputReader.readInput(16, test = true)[0].split(",").map { Move.parse(it) }
    private val input = InputReader.readInput(16, test = false)[0].split(",").map { Move.parse(it) }

    fun solve1() {
        assertThat(calculateOrder(testInput, ('a'..'e').toList())).isEqualTo("baedc")
        println("Test 1 passed. Calculating real input...")
        println(calculateOrder(input, ('a'..'p').toList()))
    }

    private fun calculateOrder(input: List<Move>, initialPrograms: List<Char>, repeat: Int = 1): String {
        var programs = initialPrograms
        val alreadySeenPrograms = mutableSetOf<List<Char>>()
        alreadySeenPrograms.add(programs)

        var counter = 0
        while (counter < repeat) {
            input.forEach {
                programs = it.perform(programs)
            }
            counter++
            // we need this because a billion run takes a few eternities to finish
            // and the program keeps cycling after only 30 runs 🤯
            if (programs in alreadySeenPrograms) {
                counter = repeat - (repeat % counter)
                alreadySeenPrograms.clear()
            } else {
                alreadySeenPrograms.add(programs)
            }
        }

        return programs.joinToString("")
    }

    fun solve2() {
        println(calculateOrder(input, ('a'..'p').toList(), 1_000_000_000))
    }

    abstract class Move {
        abstract fun perform(programs: List<Char>): List<Char>

        companion object {
            fun parse(s: String): Move {
                return when (s[0]) {
                    's' -> Spin(
                        s.drop(1).toInt()
                    )
                    'x' -> Exchange(
                        s.drop(1).split("/")[0].toInt(),
                        s.drop(1).split("/")[1].toInt(),
                    )
                    'p' -> Partner(s[1], s[3])
                    else -> error("Unexpected instruction ${s[0]}")
                }
            }
        }
    }
    data class Spin(val x: Int): Move() {
        override fun perform(programs: List<Char>): List<Char> {
            return programs.takeLast(x) + programs.dropLast(x)
        }
    }
    data class Exchange(val a: Int, val b: Int): Move() {
        override fun perform(programs: List<Char>): List<Char> {
            val list = programs.toMutableList()
            val aChar = list[a]
            val bChar = list[b]

            list[a] = bChar
            list[b] = aChar

            return list
        }
    }
    data class Partner(val a: Char, val b: Char): Move() {
        override fun perform(programs: List<Char>): List<Char> {
            val indexOfA = programs.indexOf(a)
            val indexOfB = programs.indexOf(b)

            return Exchange(indexOfA, indexOfB).perform(programs)
        }
    }
}
