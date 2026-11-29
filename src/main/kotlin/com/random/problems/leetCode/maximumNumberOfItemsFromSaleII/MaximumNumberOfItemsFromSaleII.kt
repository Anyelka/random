package com.random.problems.leetCode.maximumNumberOfItemsFromSaleII

import com.random.util.testWithMeasuredTime

fun main() {
    val input = listOf(
        (arrayOf(intArrayOf(1,6),intArrayOf(2,4),intArrayOf(3,5)) to 19) to 5,
        (arrayOf(intArrayOf(2,8),intArrayOf(1,10),intArrayOf(6,6),intArrayOf(4,12),intArrayOf(5,20),intArrayOf(5,17)) to 35) to 7,

    )

    input.forEach {
        val (items, budget) = it.first
        it.testWithMeasuredTime { Solution1().maximumSaleItems(items, budget) }
    }
}