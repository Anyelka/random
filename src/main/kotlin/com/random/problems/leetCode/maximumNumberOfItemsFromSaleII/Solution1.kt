package com.random.problems.leetCode.maximumNumberOfItemsFromSaleII

class Solution1 {
    // Knapsack does not work: too complex
    fun maximumSaleItems(items: Array<IntArray>, budget: Int): Int {
        val n = items.size
        val freeItems = IntArray(n) { 0 }
        for(i in items.indices) {
            for(j in items.indices) {
                if(i != j && items[j][0] % items[i][0] == 0) {
                    freeItems[i]++
                }
            }
        }

        fun getFreeItem(i: Int): Int {
            return if (freeItems[i] > 0) {
                freeItems[i]--
                1
            } else {
                0
            }
        }

        val dp = IntArray(budget + 1)
        for(i in items.indices) {
            val price = items[i][1]
            for(j in price..budget) {
                dp[j] = maxOf(dp[j], dp[j-price] + 1 + getFreeItem(i))
            }
        }
        return dp[budget]
    }
}