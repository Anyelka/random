package com.random.problems.leetCode.uglyNumber3

import com.random.util.test

fun main() {
    val input = listOf(
        arrayOf(3,2,3,5) to 4,
        arrayOf(4,2,3,4) to 6,
        arrayOf(5,2,11,13) to 10,
        //arrayOf(1000000000,2,3,5) to 4,
        arrayOf(628231, 631, 2562173, 3261) to 332161555,
        arrayOf(1000000000, 2, 217983653, 336916467) to 1999999984
    )

    input.forEach {
        val (n,a,b,c) = it.first
        it.test { Solution1().nthUglyNumber(n,a,b,c) }
    }
}