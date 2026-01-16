package com.myproject.summonerstoolkit.data.local

import com.myproject.summonerstoolkit.domain.model.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StatisticsDataProvider @Inject constructor() {

    private val baseImageUrl = "https://ddragon.leagueoflegends.com/cdn/14.1.1/img/champion/"
    private val currentPatch = "14.1"

    fun getPatchStatistics(): PatchStatistics {
        val allStats = getAllStatistics()
        return PatchStatistics(
            patch = currentPatch,
            date = "10 Ocak 2024",
            roleStats = ChampionRole.entries.map { role ->
                RoleStatistics(
                    role = role,
                    champions = allStats.filter { it.role == role }.sortedBy { it.tier.rank }
                )
            },
            topWinRate = allStats.maxByOrNull { it.winRate },
            topPickRate = allStats.maxByOrNull { it.pickRate },
            topBanRate = allStats.maxByOrNull { it.banRate }
        )
    }

    fun getStatisticsByRole(role: ChampionRole): List<ChampionStatistics> {
        return getAllStatistics().filter { it.role == role }.sortedBy { it.tier.rank }
    }

    fun getChampionStatistics(championId: String): ChampionStatistics? {
        return getAllStatistics().find { it.championId.equals(championId, ignoreCase = true) }
    }

    private fun getAllStatistics(): List<ChampionStatistics> {
        return topLaneStats + jungleStats + midLaneStats + adcStats + supportStats
    }

    private val topLaneStats = listOf(
        ChampionStatistics(
            championId = "Ambessa", championName = "Ambessa",
            imageUrl = "${baseImageUrl}Ambessa.png", role = ChampionRole.TOP,
            tier = StatsTier.S_PLUS, winRate = 54.2f, pickRate = 12.5f, banRate = 28.3f,
            kda = 2.1f, gamesPlayed = 125000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Ksante", championName = "K'Sante",
            imageUrl = "${baseImageUrl}Ksante.png", role = ChampionRole.TOP,
            tier = StatsTier.S, winRate = 52.8f, pickRate = 8.2f, banRate = 15.1f,
            kda = 2.0f, gamesPlayed = 98000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Aatrox", championName = "Aatrox",
            imageUrl = "${baseImageUrl}Aatrox.png", role = ChampionRole.TOP,
            tier = StatsTier.S, winRate = 51.5f, pickRate = 10.8f, banRate = 12.4f,
            kda = 1.9f, gamesPlayed = 145000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Darius", championName = "Darius",
            imageUrl = "${baseImageUrl}Darius.png", role = ChampionRole.TOP,
            tier = StatsTier.A_PLUS, winRate = 51.2f, pickRate = 7.5f, banRate = 18.2f,
            kda = 1.8f, gamesPlayed = 112000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Fiora", championName = "Fiora",
            imageUrl = "${baseImageUrl}Fiora.png", role = ChampionRole.TOP,
            tier = StatsTier.A_PLUS, winRate = 51.0f, pickRate = 6.2f, banRate = 8.5f,
            kda = 1.9f, gamesPlayed = 85000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Camille", championName = "Camille",
            imageUrl = "${baseImageUrl}Camille.png", role = ChampionRole.TOP,
            tier = StatsTier.A, winRate = 50.5f, pickRate = 5.8f, banRate = 5.2f,
            kda = 2.0f, gamesPlayed = 72000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Jax", championName = "Jax",
            imageUrl = "${baseImageUrl}Jax.png", role = ChampionRole.TOP,
            tier = StatsTier.A, winRate = 50.8f, pickRate = 5.5f, banRate = 4.8f,
            kda = 1.8f, gamesPlayed = 78000, patch = currentPatch, trend = StatsTrend.FALLING
        ),
        ChampionStatistics(
            championId = "Garen", championName = "Garen",
            imageUrl = "${baseImageUrl}Garen.png", role = ChampionRole.TOP,
            tier = StatsTier.B, winRate = 50.2f, pickRate = 4.2f, banRate = 2.1f,
            kda = 1.7f, gamesPlayed = 65000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Mordekaiser", championName = "Mordekaiser",
            imageUrl = "${baseImageUrl}Mordekaiser.png", role = ChampionRole.TOP,
            tier = StatsTier.B, winRate = 49.8f, pickRate = 3.8f, banRate = 3.5f,
            kda = 1.6f, gamesPlayed = 58000, patch = currentPatch, trend = StatsTrend.FALLING
        ),
        ChampionStatistics(
            championId = "Sion", championName = "Sion",
            imageUrl = "${baseImageUrl}Sion.png", role = ChampionRole.TOP,
            tier = StatsTier.C, winRate = 48.5f, pickRate = 2.5f, banRate = 1.2f,
            kda = 1.5f, gamesPlayed = 42000, patch = currentPatch, trend = StatsTrend.FALLING
        )
    )

    private val jungleStats = listOf(
        ChampionStatistics(
            championId = "Viego", championName = "Viego",
            imageUrl = "${baseImageUrl}Viego.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.S_PLUS, winRate = 53.5f, pickRate = 14.2f, banRate = 22.5f,
            kda = 2.3f, gamesPlayed = 185000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "LeeSin", championName = "Lee Sin",
            imageUrl = "${baseImageUrl}LeeSin.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.S, winRate = 51.2f, pickRate = 18.5f, banRate = 8.2f,
            kda = 2.1f, gamesPlayed = 225000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Graves", championName = "Graves",
            imageUrl = "${baseImageUrl}Graves.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.S, winRate = 52.1f, pickRate = 9.8f, banRate = 6.5f,
            kda = 2.0f, gamesPlayed = 142000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Elise", championName = "Elise",
            imageUrl = "${baseImageUrl}Elise.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.A_PLUS, winRate = 51.5f, pickRate = 5.2f, banRate = 3.8f,
            kda = 2.2f, gamesPlayed = 68000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Rek'Sai", championName = "Rek'Sai",
            imageUrl = "${baseImageUrl}RekSai.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.A, winRate = 50.8f, pickRate = 3.5f, banRate = 1.2f,
            kda = 1.9f, gamesPlayed = 45000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Kayn", championName = "Kayn",
            imageUrl = "${baseImageUrl}Kayn.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.A, winRate = 50.5f, pickRate = 8.8f, banRate = 5.5f,
            kda = 2.0f, gamesPlayed = 125000, patch = currentPatch, trend = StatsTrend.FALLING
        ),
        ChampionStatistics(
            championId = "Hecarim", championName = "Hecarim",
            imageUrl = "${baseImageUrl}Hecarim.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.B, winRate = 49.8f, pickRate = 4.2f, banRate = 2.8f,
            kda = 1.8f, gamesPlayed = 62000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Amumu", championName = "Amumu",
            imageUrl = "${baseImageUrl}Amumu.png", role = ChampionRole.JUNGLE,
            tier = StatsTier.B, winRate = 51.2f, pickRate = 3.5f, banRate = 1.5f,
            kda = 1.7f, gamesPlayed = 52000, patch = currentPatch, trend = StatsTrend.STABLE
        )
    )

    private val midLaneStats = listOf(
        ChampionStatistics(
            championId = "Aurora", championName = "Aurora",
            imageUrl = "${baseImageUrl}Aurora.png", role = ChampionRole.MID,
            tier = StatsTier.S_PLUS, winRate = 54.8f, pickRate = 15.2f, banRate = 35.5f,
            kda = 2.5f, gamesPlayed = 195000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Ahri", championName = "Ahri",
            imageUrl = "${baseImageUrl}Ahri.png", role = ChampionRole.MID,
            tier = StatsTier.S, winRate = 52.5f, pickRate = 12.8f, banRate = 8.2f,
            kda = 2.3f, gamesPlayed = 175000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Syndra", championName = "Syndra",
            imageUrl = "${baseImageUrl}Syndra.png", role = ChampionRole.MID,
            tier = StatsTier.S, winRate = 51.8f, pickRate = 8.5f, banRate = 5.2f,
            kda = 2.1f, gamesPlayed = 112000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Zed", championName = "Zed",
            imageUrl = "${baseImageUrl}Zed.png", role = ChampionRole.MID,
            tier = StatsTier.A_PLUS, winRate = 51.2f, pickRate = 10.5f, banRate = 18.5f,
            kda = 2.2f, gamesPlayed = 158000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Yasuo", championName = "Yasuo",
            imageUrl = "${baseImageUrl}Yasuo.png", role = ChampionRole.MID,
            tier = StatsTier.A, winRate = 49.8f, pickRate = 12.2f, banRate = 15.8f,
            kda = 1.9f, gamesPlayed = 185000, patch = currentPatch, trend = StatsTrend.FALLING
        ),
        ChampionStatistics(
            championId = "Yone", championName = "Yone",
            imageUrl = "${baseImageUrl}Yone.png", role = ChampionRole.MID,
            tier = StatsTier.A, winRate = 50.2f, pickRate = 11.5f, banRate = 22.5f,
            kda = 2.0f, gamesPlayed = 172000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Lux", championName = "Lux",
            imageUrl = "${baseImageUrl}Lux.png", role = ChampionRole.MID,
            tier = StatsTier.B, winRate = 50.5f, pickRate = 5.8f, banRate = 2.5f,
            kda = 2.1f, gamesPlayed = 82000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Veigar", championName = "Veigar",
            imageUrl = "${baseImageUrl}Veigar.png", role = ChampionRole.MID,
            tier = StatsTier.B, winRate = 51.8f, pickRate = 4.2f, banRate = 3.8f,
            kda = 1.8f, gamesPlayed = 65000, patch = currentPatch, trend = StatsTrend.RISING
        )
    )

    private val adcStats = listOf(
        ChampionStatistics(
            championId = "Jinx", championName = "Jinx",
            imageUrl = "${baseImageUrl}Jinx.png", role = ChampionRole.ADC,
            tier = StatsTier.S_PLUS, winRate = 53.2f, pickRate = 18.5f, banRate = 12.2f,
            kda = 2.4f, gamesPlayed = 225000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Jhin", championName = "Jhin",
            imageUrl = "${baseImageUrl}Jhin.png", role = ChampionRole.ADC,
            tier = StatsTier.S, winRate = 52.1f, pickRate = 15.2f, banRate = 5.8f,
            kda = 2.5f, gamesPlayed = 195000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Caitlyn", championName = "Caitlyn",
            imageUrl = "${baseImageUrl}Caitlyn.png", role = ChampionRole.ADC,
            tier = StatsTier.S, winRate = 51.5f, pickRate = 12.8f, banRate = 8.5f,
            kda = 2.2f, gamesPlayed = 165000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Vayne", championName = "Vayne",
            imageUrl = "${baseImageUrl}Vayne.png", role = ChampionRole.ADC,
            tier = StatsTier.A_PLUS, winRate = 51.8f, pickRate = 8.5f, banRate = 10.2f,
            kda = 2.1f, gamesPlayed = 125000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Kai'Sa", championName = "Kai'Sa",
            imageUrl = "${baseImageUrl}Kaisa.png", role = ChampionRole.ADC,
            tier = StatsTier.A, winRate = 50.2f, pickRate = 14.5f, banRate = 6.2f,
            kda = 2.0f, gamesPlayed = 185000, patch = currentPatch, trend = StatsTrend.FALLING
        ),
        ChampionStatistics(
            championId = "Ezreal", championName = "Ezreal",
            imageUrl = "${baseImageUrl}Ezreal.png", role = ChampionRole.ADC,
            tier = StatsTier.A, winRate = 49.5f, pickRate = 18.2f, banRate = 2.8f,
            kda = 2.1f, gamesPlayed = 235000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "MissFortune", championName = "Miss Fortune",
            imageUrl = "${baseImageUrl}MissFortune.png", role = ChampionRole.ADC,
            tier = StatsTier.B, winRate = 50.8f, pickRate = 6.5f, banRate = 2.2f,
            kda = 2.0f, gamesPlayed = 95000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Ashe", championName = "Ashe",
            imageUrl = "${baseImageUrl}Ashe.png", role = ChampionRole.ADC,
            tier = StatsTier.B, winRate = 50.5f, pickRate = 5.8f, banRate = 1.5f,
            kda = 2.2f, gamesPlayed = 82000, patch = currentPatch, trend = StatsTrend.STABLE
        )
    )

    private val supportStats = listOf(
        ChampionStatistics(
            championId = "Thresh", championName = "Thresh",
            imageUrl = "${baseImageUrl}Thresh.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.S_PLUS, winRate = 52.5f, pickRate = 12.8f, banRate = 8.5f,
            kda = 2.8f, gamesPlayed = 165000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Nautilus", championName = "Nautilus",
            imageUrl = "${baseImageUrl}Nautilus.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.S, winRate = 52.2f, pickRate = 8.5f, banRate = 12.2f,
            kda = 2.5f, gamesPlayed = 112000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Leona", championName = "Leona",
            imageUrl = "${baseImageUrl}Leona.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.S, winRate = 51.8f, pickRate = 9.2f, banRate = 6.5f,
            kda = 2.4f, gamesPlayed = 125000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Lulu", championName = "Lulu",
            imageUrl = "${baseImageUrl}Lulu.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.A_PLUS, winRate = 51.5f, pickRate = 7.8f, banRate = 5.8f,
            kda = 3.2f, gamesPlayed = 105000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Nami", championName = "Nami",
            imageUrl = "${baseImageUrl}Nami.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.A, winRate = 51.2f, pickRate = 6.5f, banRate = 2.8f,
            kda = 3.0f, gamesPlayed = 88000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Blitzcrank", championName = "Blitzcrank",
            imageUrl = "${baseImageUrl}Blitzcrank.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.A, winRate = 50.8f, pickRate = 5.5f, banRate = 15.5f,
            kda = 2.2f, gamesPlayed = 75000, patch = currentPatch, trend = StatsTrend.STABLE
        ),
        ChampionStatistics(
            championId = "Soraka", championName = "Soraka",
            imageUrl = "${baseImageUrl}Soraka.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.B, winRate = 51.5f, pickRate = 4.2f, banRate = 3.5f,
            kda = 3.5f, gamesPlayed = 58000, patch = currentPatch, trend = StatsTrend.RISING
        ),
        ChampionStatistics(
            championId = "Janna", championName = "Janna",
            imageUrl = "${baseImageUrl}Janna.png", role = ChampionRole.SUPPORT,
            tier = StatsTier.B, winRate = 51.2f, pickRate = 3.8f, banRate = 1.8f,
            kda = 3.8f, gamesPlayed = 52000, patch = currentPatch, trend = StatsTrend.STABLE
        )
    )
}
