package day7

import Assert.Companion.assertThat

class Day7 {

    private val testInput = InputReader.readInput(7, test = true).map { Program.parse(it) }
    private val input = InputReader.readInput(7, test = false).map { Program.parse(it) }

    fun solve1() {
        assertThat(findBottomProgram(testInput).name).isEqualTo("tknk")
        println("Test 1 passed. Calculating real input...")
        println(findBottomProgram(input).name)
    }

    private fun findBottomProgram(input: List<Program>): Program {
        return input.find { program ->
            input.none { it.children.contains(program.name) }
        }!!
    }

    fun solve2() {
        assertThat(findUnbalancedProgram(testInput)).isEqualTo(60)
        println("Test 2 passed. Calculating real input...")
        println(findUnbalancedProgram(input))
    }

    private fun findUnbalancedProgram(input: List<Program>): Int {
        val bottomProgram = findBottomProgram(input)
        val programMap = input.associateBy { it.name }
        return findUnbalancedWeight(bottomProgram, programMap).second!!
    }

    private fun findUnbalancedWeight(root: Program, programMap: Map<String, Program>): Pair<Int, Int?> {
        if (root.children.isEmpty()) {
            return Pair(root.weight, null)
        }

        val childWeights = root.children.map { childName ->
            val childProgram = programMap[childName]!!
            Pair(childProgram, findUnbalancedWeight(childProgram, programMap))
        }

        val weightCounts = childWeights.groupingBy { it.second.first }.eachCount()
        if (weightCounts.size > 1) {
            // There is an imbalance
            val (unbalancedWeight, _) = weightCounts.minByOrNull { it.value }!!
            val (correctWeight, _) = weightCounts.maxByOrNull { it.value }!!
            val unbalancedProgram = childWeights.find { it.second.first == unbalancedWeight }!!.first
            val difference = correctWeight - unbalancedWeight
            return Pair(root.weight + childWeights.sumOf { it.second.first } + difference, unbalancedProgram.weight + difference) // Return the corrected weight
        }
        return Pair(
            root.weight + childWeights.sumOf { it.second.first },
            childWeights.find { it.second.second != null }?.second?.second
        )
    }

    data class Program(val name: String, val weight: Int, val children: List<String>) {
        companion object {
            fun parse(line: String): Program {
                val split = line.split("->").map { it.trim() }
                val nameWeight = split[0].split(" ").map { it.trim() }
                val name = nameWeight[0]
                val weight = nameWeight[1].removePrefix("(").removeSuffix(")").toInt()

                val children = if (split.size > 1) {
                    split[1].split(",").map { it.trim() }
                } else {
                    emptyList()
                }
                return Program(name, weight, children)
            }
        }
    }
}
