package com.example.lottomate.domain

data class LottoFilter(
    val oddMin: Int = 2,
    val oddMax: Int = 4,
    val highMin: Int = 2,
    val highMax: Int = 4,
    val allowConsecutive: Boolean = true
) {
    fun matches(numbers: List<Int>): Boolean {
        val odd = numbers.count { it % 2 == 1 }
        val high = numbers.count { it >= 23 }
        val hasConsecutive = numbers.zipWithNext().any { (a, b) -> b - a == 1 }
        return odd in oddMin..oddMax &&
            high in highMin..highMax &&
            (allowConsecutive || !hasConsecutive)
    }
}
