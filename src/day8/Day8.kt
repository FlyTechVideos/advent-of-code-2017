package day8

import Assert.Companion.assertThat

class Day8 {

    private val testInput = InputReader.readInput(8, test = true).map { Instruction.parse(it) }
    private val input = InputReader.readInput(8, test = false).map { Instruction.parse(it) }

    fun solve1() {
        assertThat(findLargestValue(testInput)).isEqualTo(1)
        println("Test 1 passed. Calculating real input...")
        println(findLargestValue(input))
    }

    private fun findLargestValue(instructions: List<Instruction>): Int {
        val memory = mutableMapOf<String, Int>()
        instructions.forEach { it.execute(memory) }
        return memory.values.maxOrNull() ?: 0
    }

    fun solve2() {
        assertThat(findLargestValueEver(testInput)).isEqualTo(10)
        println("Test 2 passed. Calculating real input...")
        println(findLargestValueEver(input))
    }

    private fun findLargestValueEver(instructions: List<Instruction>): Int {
        val memory = mutableMapOf<String, Int>()
        var maxEver = Int.MIN_VALUE
        instructions.forEach {
            it.execute(memory)
            val currentMax = memory.values.maxOrNull() ?: 0
            if (currentMax > maxEver) {
                maxEver = currentMax
            }
        }
        return maxEver
    }

    enum class Command { INC, DEC }
    enum class ConditionOperator {
        GT, LT, GTE, LTE, EQ, NEQ;

        fun test(a: Int, b: Int): Boolean {
            return when (this) {
                GT -> a > b
                LT -> a < b
                GTE -> a >= b
                LTE -> a <= b
                EQ -> a == b
                NEQ -> a != b
            }
        }

        companion object {
            fun parse(s: String): ConditionOperator {
                return when (s) {
                    ">" -> GT
                    "<" -> LT
                    ">=" -> GTE
                    "<=" -> LTE
                    "==" -> EQ
                    "!=" -> NEQ
                    else -> throw IllegalArgumentException("Unknown condition: $s")
                }
            }
        }
    }
    data class Condition(val register: String, val operator: ConditionOperator, val compareTo: Int) {
        companion object {
            fun parse(s: String): Condition {
                val parts = s.split(" ")
                return Condition(
                    register = parts[0],
                    operator = ConditionOperator.parse(parts[1]),
                    compareTo = parts[2].toInt()
                )
            }
        }

        fun test(registerValue: Int, amount: Int): Boolean {
            return operator.test(registerValue, amount)
        }
    }
    data class Instruction(val register: String, val command: Command, val amount: Int, val condition: Condition) {
        companion object {
            fun parse(s: String): Instruction {
                val parts = s.split(" ")
                return Instruction(
                    register = parts[0],
                    command = if (parts[1] == "inc") Command.INC else Command.DEC,
                    amount = parts[2].toInt(),
                    condition = Condition.parse(parts.subList(4, parts.size).joinToString(" "))
                )
            }
        }

        fun execute(memory: MutableMap<String, Int>) {
            val condRegisterValue = memory.getOrDefault(condition.register, 0)
            if (condition.test(condRegisterValue, condition.compareTo)) {
                val currentValue = memory.getOrDefault(register, 0)
                val newValue = if (command == Command.INC) currentValue + amount else currentValue - amount
                memory[register] = newValue
            }
        }
    }
}
