package day12

import Assert.Companion.assertThat

class Day12 {

    private val testInput = InputReader.readInput(12, test = true).map {
        it.split(" <-> ")[1].split(", ").map { it.toInt() }
    }
    private val input = InputReader.readInput(12, test = false).map {
        it.split(" <-> ")[1].split(", ").map { it.toInt() }
    }

    fun solve1() {
        assertThat(calculateGroupContent(testInput).size).isEqualTo(6)
        println("Test 1 passed. Calculating real input...")
        println(calculateGroupContent(input).size)
    }

    private fun calculateGroupContent(input: List<List<Int>>, node: Int = 0): Set<Int> {
        val visitedNodes = mutableSetOf<Int>()
        val nodesToVisit = ArrayDeque<Int>()
        nodesToVisit.add(node)

        while (nodesToVisit.isNotEmpty()) {
            val currentNode = nodesToVisit.removeFirst()
            visitedNodes.add(currentNode)

            val nextNodes = input[currentNode].filter { it !in visitedNodes }
            nodesToVisit.addAll(nextNodes)
        }

        return visitedNodes
    }

    fun solve2() {
        assertThat(calculateNumberOfGroups(testInput)).isEqualTo(2)
        println("Test 2 passed. Calculating real input...")
        println(calculateNumberOfGroups(input))
    }

    private fun calculateNumberOfGroups(input: List<List<Int>>): Int {
        val setOfNumbers = input.indices.toMutableSet()
        var groupCount = 0
        while (setOfNumbers.isNotEmpty()) {
            val groupContent = calculateGroupContent(input, setOfNumbers.first())
            val intersect = groupContent.intersect(setOfNumbers)
            if (intersect.isNotEmpty()) {
                groupCount++
                setOfNumbers.removeAll(groupContent)
            }
        }
        return groupCount
    }
}
