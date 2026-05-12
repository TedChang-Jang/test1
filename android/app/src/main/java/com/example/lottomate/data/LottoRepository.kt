package com.example.lottomate.data

import com.example.lottomate.domain.LottoFilter
import kotlin.random.Random

class LottoRepository {
    fun generateNumbers(filter: LottoFilter): List<Int> {
        repeat(300) {
            val numbers = (1..45).shuffled(Random(System.nanoTime())).take(6).sorted()
            if (filter.matches(numbers)) return numbers
        }
        return (1..45).shuffled().take(6).sorted()
    }
}
