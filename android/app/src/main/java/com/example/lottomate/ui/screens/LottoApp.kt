package com.example.lottomate.ui.screens

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lottomate.R
import com.example.lottomate.data.LottoRepository
import com.example.lottomate.domain.LottoFilter
import com.example.lottomate.ui.components.BannerAd
import com.example.lottomate.ui.components.loadAndShowInterstitial

@Composable
fun LottoApp() {
    val context = LocalContext.current
    val repo = remember { LottoRepository() }
    var allowConsecutive by remember { mutableStateOf(true) }
    val history = remember { mutableStateListOf<List<Int>>() }

    MaterialTheme {
        Column(modifier = Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Lotto Mate", style = MaterialTheme.typography.headlineSmall)
            Text("엔터테인먼트용 번호 추천 (당첨 보장 없음)")

            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("연속 숫자 허용")
                Switch(checked = allowConsecutive, onCheckedChange = { allowConsecutive = it })
            }

            Button(onClick = {
                val nums = repo.generateNumbers(LottoFilter(allowConsecutive = allowConsecutive))
                history.add(0, nums)
                if (history.size % 5 == 0 && context is Activity) {
                    loadAndShowInterstitial(context, context.getString(R.string.admob_interstitial_id))
                }
            }) {
                Text("번호 생성")
            }

            StatsCard(history)

            LazyColumn(contentPadding = PaddingValues(bottom = 80.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(history) { set ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(set.joinToString("  "), modifier = Modifier.padding(12.dp))
                    }
                }
            }

            BannerAd(adUnitId = stringResource(R.string.admob_banner_id))
        }
    }
}

@Composable
private fun StatsCard(history: List<List<Int>>) {
    val flat = history.flatten()
    val avg = if (flat.isNotEmpty()) flat.average() else 0.0
    val oddCount = flat.count { it % 2 == 1 }
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("간단 통계", style = MaterialTheme.typography.titleMedium)
            Text("평균 숫자: %.2f".format(avg))
            Text("홀수 출현 수: $oddCount")
            Text("생성 세트: ${history.size}")
        }
    }
}
