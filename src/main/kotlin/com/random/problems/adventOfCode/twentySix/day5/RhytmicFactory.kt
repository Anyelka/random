package com.random.problems.adventOfCode.twentySix.day5

import com.random.problems.other.dragonByte.twentyFive.round1.binary.getResourceAsText
import java.util.function.Function
import kotlin.time.measureTime

const val FILE_PATH = "/adventOfCode/2026/day5/TestCase"

fun main() {
    val testCases = listOf(
        "00",
        "1"
    )

    val timeTaken = measureTime {
        println("AOC day 1 - Part 1 solution:")
        testCases.forEach { printSolution(it, Part1::getAllReachableNumbers) }
        println("AOC day 1 - Part 2 solution: ")
        testCases.forEach { printSolution(it, Part2::getAllReachableNumbers) }
    }
    println("       -> Time taken: $timeTaken")
}

fun printSolution(testCase: String, function: Function<List<String>, Int>) {
    val lines = getResourceAsText("$FILE_PATH$testCase")!!.lines()
    val result = function.apply(lines)
    println("    => TestCase$testCase: $result")
}

object Part1 {
    fun getAllReachableNumbers(lines: List<String>): Int {
        return getAllReachableNumbers(lines[0])
    }

    fun getAllReachableNumbers(line: String): Int {
        val operations = line
            .split("] [")
            .map { it.replace("[", "").replace("]","") }
            .toMutableList()
            .also { it.add("<>") }


        val reachableNumbers = mutableSetOf<Int>(0)

        fun findAllReachable(num: Int, operationsLeft: Int) {
            if(operationsLeft == 0) return
            for(op in operations) {
                val next = getNext(num, op)
                reachableNumbers.add(next)
                findAllReachable(next, operationsLeft - 1)
            }
        }

        findAllReachable(0,3)
        return reachableNumbers.sum()
    }
}

object Part2 {
    fun getAllReachableNumbers(lines: List<String>): Int {
        return getAllReachableNumbers(lines[0])
    }

    fun getAllReachableNumbers(line: String): Int {
        val operations = line
            .split("] [")
            .map { it.replace("[", "").replace("]","") }


        val reachableNumbers = mutableSetOf<Int>()

        // TC: O(10000)
        fun findAllReachable(num: Int) {
            if(num > 9999) return
            reachableNumbers.add(num)
            for(op in operations) {
                val next = getNext(num, op)
                if(next !in reachableNumbers) {
                    findAllReachable(next)
                }
            }
        }

        findAllReachable(0)
        return reachableNumbers.sum()
    }

}

private val NUMBER = Regex("\\d+")
private val ARROW = Regex("\\d+->\\d+")
private val MULTIPLY = Regex("\\*\\d+")
private val DIVIDE = Regex("/\\d+")

fun getNext(num: Int, operation: String): Int {
    return when {
        NUMBER.matches(operation) -> num * 10 + operation.toInt()
        ARROW.matches(operation) -> {
            val (source, target) = operation.split("->")
            num.toString().map { if ("" + it == source) target else it }.joinToString("").toInt()
        }
        MULTIPLY.matches(operation) -> {
            val other = operation.replace("*", "").toInt()
            return num * other
        }
        DIVIDE.matches(operation) ->  {
            val other = operation.replace("/", "").toInt()
            return num / other
        }
        operation == "oct" -> num.toString(8).toInt()
        operation == "bksp" -> num / 10
        else -> num
    }
}