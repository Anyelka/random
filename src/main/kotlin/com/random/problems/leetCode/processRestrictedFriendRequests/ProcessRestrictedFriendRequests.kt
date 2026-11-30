package com.random.problems.leetCode.processRestrictedFriendRequests

import com.random.util.test
import com.random.util.testWithMeasuredTime

fun main() {
    val input = listOf(
        Triple(3, arrayOf(intArrayOf(0,1)), arrayOf(intArrayOf(0,2),intArrayOf(2,1))) to booleanArrayOf(true, false),
        Triple(3, arrayOf(intArrayOf(0,1)), arrayOf(intArrayOf(1,2),intArrayOf(0,2))) to booleanArrayOf(true, false),
        Triple(5, arrayOf(intArrayOf(0,1),intArrayOf(1,2),intArrayOf(2,3)), arrayOf(intArrayOf(0,4),intArrayOf(1,2),intArrayOf(3,1),intArrayOf(3,4))) to booleanArrayOf(true,false,true,false)
        //Triple() to booleanArrayOf()
    )

    input.forEach {
        val (n, restrictions, requests) = it.first
        it.test { Solution1().friendRequests(n, restrictions, requests) }
    }
}