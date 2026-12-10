package com.random.problems.adventOfCode.twentySix.day4


import com.random.problems.other.dragonByte.twentyFive.round1.binary.getResourceAsText
import java.util.function.Function
import kotlin.time.measureTime

const val FILE_PATH = "/adventOfCode/2026/day4/TestCase"

fun main() {
    val testCases1 = listOf(
        "00",
        "0",
        "1"
    )

    val testCases2 = listOf(
        "01",
        "1"
    )

    val timeTaken = measureTime {
        println("AOC day 1 - Part 1 solution:")
        testCases1.forEach { printSolution(it, Part1::getRequiredInstructionCount) }
        println("AOC day 1 - Part 2 solution: ")
        testCases2.forEach { printSolution(it, Part2::getRequiredInstructionCount) }
    }
    println("       -> Time taken: $timeTaken")
}

fun printSolution(testCase: String, function: Function<List<String>,Int>) {
    val lines = getResourceAsText("$FILE_PATH$testCase")!!.lines()
    val result = function.apply(lines)
    println("    => TestCase$testCase: $result")
}

object Part1 {
    fun getRequiredInstructionCount(lines: List<String>): Int {
        return lines.sumOf { getRequiredInstructionCount(it) }
    }

    fun getRequiredInstructionCount(line: String): Int {
        val n = line.length
        for(length in 1 until n) {
            var isValid = true
            var i = 0
            val charsAtIndex = CharArray(n) { '?' }
            while(i < n) {
                val current = line[i]
                val index = i % length
                val required = charsAtIndex[index]
                if(!(required == '?' || current == '?' || required == current)) {
                    isValid = false
                    break
                }
                if(current != '?') charsAtIndex[index] = current
                i++
            }

            if(isValid) {
                return length
            }
        }
        return n
    }
}

object Part2 {
    fun getRequiredInstructionCount(lines: List<String>): Int {
        return getRequiredInstructionCount(lines.joinToString(""))
    }

    fun getRequiredInstructionCount(line: String): Int {
        val n = line.length
        for(length in 1 until n) {
            var isValid = true
            var i = 0
            val charsAtIndex = CharArray(n) { '?' }
            while(i < n) {
                val current = line[i]
                val index = i % length
                val required = charsAtIndex[index]
                if(!(required == '?' || current == '?' || required == current)) {
                    isValid = false
                    break
                }
                if(current != '?') charsAtIndex[index] = current
                i++
            }

            if(isValid) {
                return length
            }
        }
        return n
    }
}