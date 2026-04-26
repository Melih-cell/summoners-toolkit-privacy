package com.myproject.summonerstoolkit.domain.model

data class ProBuild(
    val championId: String,
    val championName: String,
    val role: String,
    val player: String,
    val team: String,
    val region: String,
    val result: String,
    val kda: String,
    val gameDurationMin: Int,
    val itemIds: List<String>,
    val startingItems: List<String>,
    val runeKeystone: String,
    val runePrimary: String,
    val runeSecondary: String,
    val summonerSpells: List<String>,
    val skillOrder: String,
    val matchUrl: String? = null,
    val playedAt: String? = null
) {
    val isWin: Boolean get() = result.equals("WIN", ignoreCase = true)
}

data class ProBuildsSnapshot(
    val gamePatch: String,
    val updatedAt: String,
    val builds: List<ProBuild>
)
