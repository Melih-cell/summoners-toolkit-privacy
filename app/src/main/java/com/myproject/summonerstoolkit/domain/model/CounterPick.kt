package com.myproject.summonerstoolkit.domain.model

data class CounterData(
    val championId: String,
    val championName: String,
    val counters: List<CounterChampion>,
    val strongAgainst: List<CounterChampion>,
    val synergies: List<SynergyChampion>
)

data class CounterChampion(
    val championId: String,
    val championName: String,
    val imageUrl: String,
    val winRate: Float,
    val pickRate: Float,
    val difficulty: CounterDifficulty,
    val tips: List<String>
)

data class SynergyChampion(
    val championId: String,
    val championName: String,
    val imageUrl: String,
    val winRate: Float,
    val synergyScore: Float,
    val role: String
)

enum class CounterDifficulty(val displayName: String, val color: Long) {
    EASY("Kolay", 0xFF4CAF50),
    MEDIUM("Orta", 0xFFFF9800),
    HARD("Zor", 0xFFF44336)
}
