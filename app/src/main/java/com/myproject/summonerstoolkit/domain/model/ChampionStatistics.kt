package com.myproject.summonerstoolkit.domain.model

data class ChampionStatistics(
    val championId: String,
    val championName: String,
    val imageUrl: String,
    val role: ChampionRole,
    val tier: StatsTier,
    val winRate: Float,
    val pickRate: Float,
    val banRate: Float,
    val kda: Float,
    val gamesPlayed: Int,
    val patch: String,
    val trend: StatsTrend,
    val counters: List<String> = emptyList(),
    val strongAgainst: List<String> = emptyList()
)

// ChampionRole is defined in Build.kt

enum class StatsTier(val displayName: String, val color: Long, val rank: Int) {
    S_PLUS("S+", 0xFFFF4560, 1),
    S("S", 0xFFFF6B6B, 2),
    A_PLUS("A+", 0xFFFF9F43, 3),
    A("A", 0xFFFFBE76, 4),
    B("B", 0xFF4CAF50, 5),
    C("C", 0xFF54A0FF, 6),
    D("D", 0xFF9E9E9E, 7)
}

enum class StatsTrend(val displayName: String, val icon: String, val color: Long) {
    RISING("Yükseliyor", "📈", 0xFF4CAF50),
    STABLE("Stabil", "➡️", 0xFFFF9800),
    FALLING("Düşüyor", "📉", 0xFFF44336)
}

data class RoleStatistics(
    val role: ChampionRole,
    val champions: List<ChampionStatistics>
)

data class PatchStatistics(
    val patch: String,
    val date: String,
    val roleStats: List<RoleStatistics>,
    val topWinRate: ChampionStatistics?,
    val topPickRate: ChampionStatistics?,
    val topBanRate: ChampionStatistics?
)
