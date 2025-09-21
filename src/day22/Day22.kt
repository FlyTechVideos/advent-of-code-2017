package day22

import Assert.Companion.assertThat
import InputReader

class Day22 {

    private val testInput = InputReader.readInput(22, test = true).let { Grid.parse(it) }
    private val input = InputReader.readInput(22, test = false).let { Grid.parse(it) }

    fun solve1() {
        assertThat(countInfections1(testInput)).isEqualTo(5587)
        println("Test 1 passed. Calculating real input...")
        println(countInfections1(input))
    }

    private fun countInfections1(grid: Grid): Int {
        var grid = grid
        var infections = 0
        repeat(10000) {
            val pair = grid.step()
            grid = pair.first
            if (pair.second) infections++

        }
        return infections
    }

    fun solve2() {
        assertThat(countInfections2(testInput)).isEqualTo(2511944)
        println("Test 2 passed. Calculating real input...")
        println(countInfections2(input))
    }

    private fun countInfections2(grid: Grid): Int {
        var grid = grid
        var infections = 0
        repeat(10_000_000) {
            val pair = grid.step2()
            grid = pair.first
            if (pair.second) infections++

        }
        return infections
    }

    data class InfectedNode(val x: Int, val y: Int)
    data class VirusCarrier(val x: Int, val y: Int, val direction: Direction) {
        fun asInfectedNode() = InfectedNode(x, y)
    }
    data class Grid(
        var carrier: VirusCarrier,
        val infectedNodes: MutableSet<InfectedNode>,
        val weakenedNodes: MutableSet<InfectedNode> = mutableSetOf(),
        val flaggedNodes: MutableSet<InfectedNode> = mutableSetOf(),
    ) {
        companion object {
            fun parse(input: List<String>): Grid {
                val carrier = VirusCarrier(input.size / 2, input[0].length / 2, Direction.NORTH)
                val infectedNodes = mutableListOf<InfectedNode>()
                input.forEachIndexed { y, row ->
                    row.forEachIndexed { x, char ->
                        if (char == '#') {
                            infectedNodes.add(InfectedNode(x, y))
                        }
                    }
                }
                return Grid(carrier, infectedNodes.toMutableSet())
            }
        }

        fun step(): Pair<Grid, Boolean> {
            val currentNodeInfected = isInfected()
            val newDirection = if (currentNodeInfected) {
                carrier.direction.turnRight()
            } else {
                carrier.direction.turnLeft()
            }

            val currentNode = carrier.asInfectedNode()
            carrier = newDirection.moveCarrier(carrier)
            return if (currentNodeInfected) {
                infectedNodes -= currentNode
                Pair(this, false)
            } else {
                infectedNodes += currentNode
                Pair(this, true)
            }
        }

        fun step2(): Pair<Grid, Boolean> {
            val currentNodeInfected = isInfected()
            val currentNodeWeakened = carrier.asInfectedNode() in weakenedNodes
            val currentNodeFlagged = carrier.asInfectedNode() in flaggedNodes

            val newDirection = when {
                currentNodeInfected -> carrier.direction.turnRight()
                currentNodeWeakened -> carrier.direction
                currentNodeFlagged -> carrier.direction.turnLeft().turnLeft()
                else -> carrier.direction.turnLeft()
            }

            val currentNode = carrier.asInfectedNode()
            carrier = newDirection.moveCarrier(carrier)

            return when {
                currentNodeInfected -> {
                    infectedNodes -= currentNode
                    flaggedNodes += currentNode
                    Pair(this, false)
                }

                currentNodeWeakened -> {
                    infectedNodes += currentNode
                    weakenedNodes -= currentNode
                    Pair(this, true)
                }

                currentNodeFlagged -> {
                    flaggedNodes -= currentNode
                    Pair(this, false)
                }

                else -> {
                    weakenedNodes += currentNode
                    Pair(this, false)
                }
            }
        }

        fun isInfected(): Boolean {
            return carrier.asInfectedNode() in infectedNodes
        }
    }

    enum class Direction {
        NORTH, EAST, SOUTH, WEST;

        fun turnLeft(): Direction {
            return when (this) {
                NORTH -> WEST
                WEST -> SOUTH
                SOUTH -> EAST
                EAST -> NORTH
            }
        }

        fun turnRight(): Direction {
            return when (this) {
                NORTH -> EAST
                EAST -> SOUTH
                SOUTH -> WEST
                WEST -> NORTH
            }
        }

        fun moveCarrier(carrier: VirusCarrier): VirusCarrier {
            return when (this) {
                NORTH -> carrier.copy(y = carrier.y - 1, direction = this)
                EAST -> carrier.copy(x = carrier.x + 1, direction = this)
                SOUTH -> carrier.copy(y = carrier.y + 1, direction = this)
                WEST -> carrier.copy(x = carrier.x - 1, direction = this)
            }
        }
    }

}
