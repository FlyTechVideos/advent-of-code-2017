package day25

import Assert.Companion.assertThat

class Day25 {

    private val testInput = InputReader.readInput(25, split = false, test = true)[0].let { Machine.parse(it) }
    private val input = InputReader.readInput(25, split = false, test = false)[0].let { Machine.parse(it) }

    fun solve1() {
        assertThat(runTheTuringMachine(testInput)).isEqualTo(3)
        println("Test 1 passed. Calculating real input...")
        println(runTheTuringMachine(input))
    }

    private fun runTheTuringMachine(machine: Machine): Int {
        return machine.run()
    }

    data class Machine(
        var state: Char,
        var cursor: Int,
        val steps: Int,
        val transitions: Map<Pair<Char, Int>, Triple<Int, Int, Char>>,
        val tape: MutableMap<Int, Int> = mutableMapOf()
    ) {
        companion object {
            fun parse(input: String): Machine {
                val nl = System.lineSeparator()
                val split = input.split("$nl$nl")

                val startingState = split[0].substringAfter("Begin in state ").substringBefore('.').first()
                val steps = split[0].substringAfter("Perform a diagnostic checksum after ").substringBefore(' ').toInt()

                val transitions = split.drop(1).flatMap {
                    val lines = it.lines()
                    val state = lines[0].substringAfter("In state ").substringBefore(':').first()

                    val zeroWrite = lines[2].substringAfter("Write the value ").substringBefore('.').toInt()
                    val zeroMove = if (lines[3].contains("right")) 1 else -1
                    val zeroNext = lines[4].substringAfter("Continue with state ").substringBefore('.').first()

                    val oneWrite = lines[6].substringAfter("Write the value ").substringBefore('.').toInt()
                    val oneMove = if (lines[7].contains("right")) 1 else -1
                    val oneNext = lines[8].substringAfter("Continue with state ").substringBefore('.').first()

                    listOf(
                        Pair(state, 0) to Triple(zeroWrite, zeroMove, zeroNext),
                        Pair(state, 1) to Triple(oneWrite, oneMove, oneNext)
                    )
                }.toMap()

                return Machine(
                    state = startingState,
                    cursor = 0,
                    steps = steps,
                    transitions = transitions
                )
            }
        }

        fun runStep() {
            val currentValue = tape.getOrDefault(cursor, 0)
            val (writeValue, moveDirection, nextState) = transitions[Pair(state, currentValue)]!!
            tape[cursor] = writeValue
            cursor += moveDirection
            state = nextState
        }

        fun run(): Int {
            repeat(steps) {
                runStep()
            }
            return tape.values.count { it == 1 }
        }
    }

    fun solve2() {
        println("Merry Christmas! 🎅🎄")
    }
}
