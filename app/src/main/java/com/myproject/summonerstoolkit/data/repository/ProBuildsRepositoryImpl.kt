package com.myproject.summonerstoolkit.data.repository

import android.util.Log
import com.myproject.summonerstoolkit.data.remote.dto.RemoteProBuildDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteProBuildsDto
import com.myproject.summonerstoolkit.data.remote.scraper.ProBuildsScraper
import com.myproject.summonerstoolkit.domain.model.ProBuild
import com.myproject.summonerstoolkit.domain.model.ProBuildsSnapshot
import com.myproject.summonerstoolkit.domain.repository.ProBuildsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProBuildsRepositoryImpl @Inject constructor(
    private val remoteConfigRepository: RemoteConfigRepository,
    private val scraper: ProBuildsScraper
) : ProBuildsRepository {

    companion object {
        private const val TAG = "ProBuildsRepo"
    }

    override suspend fun getProBuilds(forceRefresh: Boolean): ProBuildsSnapshot? = withContext(Dispatchers.IO) {
        // Primary source: curated remote config (fast, reliable)
        val remote = runCatching { remoteConfigRepository.getProBuilds(forceRefresh) }.getOrNull()
        if (remote != null && remote.builds.isNotEmpty()) return@withContext remote.toDomain()

        // Fallback: scrape on-demand. Heavier, only used when remote config is empty.
        val scraped = runCatching { scraper.scrapeRecentBuilds() }.getOrNull()
        if (scraped != null && scraped.builds.isNotEmpty()) return@withContext scraped.toDomain()

        Log.w(TAG, "No pro builds available from any source")
        null
    }

    override suspend fun getProBuildsForChampion(
        championId: String,
        forceRefresh: Boolean
    ): ProBuildsSnapshot? = withContext(Dispatchers.IO) {
        val all = getProBuilds(forceRefresh) ?: return@withContext null
        all.copy(builds = all.builds.filter { it.championId.equals(championId, ignoreCase = true) })
    }
}

private fun RemoteProBuildsDto.toDomain(): ProBuildsSnapshot =
    ProBuildsSnapshot(
        gamePatch = gamePatch,
        updatedAt = updatedAt,
        builds = builds.map { it.toDomain() }
    )

private fun RemoteProBuildDto.toDomain(): ProBuild =
    ProBuild(
        championId = championId,
        championName = championName,
        role = role,
        player = player,
        team = team,
        region = region,
        result = result,
        kda = kda,
        gameDurationMin = gameDurationMin,
        itemIds = itemIds,
        startingItems = startingItems,
        runeKeystone = runeKeystone,
        runePrimary = runePrimary,
        runeSecondary = runeSecondary,
        summonerSpells = summonerSpells,
        skillOrder = skillOrder,
        matchUrl = matchUrl,
        playedAt = playedAt
    )
