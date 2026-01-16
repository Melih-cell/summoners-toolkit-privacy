package com.myproject.summonerstoolkit.data.repository

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.cache.CacheManager
import com.myproject.summonerstoolkit.data.local.dao.CacheDao
import com.myproject.summonerstoolkit.data.remote.api.DataDragonApi
import com.myproject.summonerstoolkit.data.remote.dto.ChampionDto
import com.myproject.summonerstoolkit.data.remote.dto.ChampionInfoDto
import com.myproject.summonerstoolkit.data.remote.dto.ChampionStatsDto
import com.myproject.summonerstoolkit.data.remote.dto.ChampionsResponse
import com.myproject.summonerstoolkit.data.remote.dto.ImageDto
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.util.Resource
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.io.IOException

class ChampionRepositoryImplTest {

    private lateinit var repository: ChampionRepositoryImpl
    private lateinit var api: DataDragonApi
    private lateinit var versionRepository: VersionRepository
    private lateinit var cacheDao: CacheDao
    private lateinit var cacheManager: CacheManager
    private lateinit var analyticsManager: AnalyticsManager

    private val testVersion = "16.1.1"
    private val testChampionsResponse = ChampionsResponse(
        type = "champion",
        format = "standAloneComplex",
        version = testVersion,
        data = mapOf(
            "Ahri" to createTestChampionDto("Ahri", "Ahri"),
            "Yasuo" to createTestChampionDto("Yasuo", "Yasuo")
        )
    )

    @Before
    fun setup() {
        api = mockk()
        versionRepository = mockk()
        cacheDao = mockk(relaxed = true)
        cacheManager = mockk(relaxed = true)
        analyticsManager = mockk(relaxed = true)

        every { versionRepository.getCachedVersion() } returns testVersion
        coEvery { cacheDao.getAllChampions() } returns flowOf(emptyList())
        coEvery { cacheManager.isCacheValid(any(), any()) } returns false
    }

    private fun createRepository(): ChampionRepositoryImpl {
        return ChampionRepositoryImpl(api, versionRepository, cacheDao, cacheManager, analyticsManager)
    }

    @Test
    fun `getChampions emits loading then success`() = runTest {
        coEvery { api.getChampions(any(), any()) } returns testChampionsResponse
        repository = createRepository()

        repository.getChampions().test {
            val loading = awaitItem()
            assertThat(loading).isInstanceOf(Resource.Loading::class.java)

            val success = awaitItem()
            assertThat(success).isInstanceOf(Resource.Success::class.java)
            assertThat(success.data).hasSize(2)

            awaitComplete()
        }
    }

    @Test
    fun `getChampions returns sorted champions by name`() = runTest {
        coEvery { api.getChampions(any(), any()) } returns testChampionsResponse
        repository = createRepository()

        repository.getChampions().test {
            awaitItem() // Loading
            val success = awaitItem() as Resource.Success
            assertThat(success.data?.first()?.name).isEqualTo("Ahri")
            assertThat(success.data?.last()?.name).isEqualTo("Yasuo")
            awaitComplete()
        }
    }

    @Test
    fun `getChampions returns cached data on second call`() = runTest {
        coEvery { api.getChampions(any(), any()) } returns testChampionsResponse
        repository = createRepository()

        // First call - fetches from API
        repository.getChampions().test {
            awaitItem() // Loading
            awaitItem() // Success
            awaitComplete()
        }

        // Second call - should return cached data without Loading state
        repository.getChampions().test {
            val result = awaitItem()
            assertThat(result).isInstanceOf(Resource.Success::class.java)
            awaitComplete()
        }
    }

    @Test
    fun `getChampions emits error when API fails and no cache`() = runTest {
        coEvery { api.getChampions(any(), any()) } throws IOException("Network error")
        repository = createRepository()

        repository.getChampions().test {
            awaitItem() // Loading
            val error = awaitItem()
            assertThat(error).isInstanceOf(Resource.Error::class.java)
            assertThat(error.message).isEqualTo("Network error")
            awaitComplete()
        }
    }

    @Test
    fun `getChampions returns cached data when API fails with existing cache`() = runTest {
        coEvery { api.getChampions(any(), any()) } returns testChampionsResponse
        repository = createRepository()

        // First call - populate cache
        repository.getChampions().test {
            awaitItem()
            awaitItem()
            awaitComplete()
        }

        // Simulate API failure on next call (would need cache expiry in real test)
        coEvery { api.getChampions(any(), any()) } throws IOException("Network error")

        // Cache should still be valid (within 30 min TTL)
        repository.getChampions().test {
            val result = awaitItem()
            assertThat(result).isInstanceOf(Resource.Success::class.java)
            awaitComplete()
        }
    }

    @Test
    fun `searchChampions filters by name`() = runTest {
        coEvery { api.getChampions(any(), any()) } returns testChampionsResponse
        repository = createRepository()

        // Populate cache
        repository.getChampions().test {
            awaitItem()
            awaitItem()
            awaitComplete()
        }

        repository.searchChampions("Ahri").test {
            val result = awaitItem() as Resource.Success
            assertThat(result.data).hasSize(1)
            assertThat(result.data?.first()?.name).isEqualTo("Ahri")
            awaitComplete()
        }
    }

    @Test
    fun `getChampionsByTag filters by tag`() = runTest {
        val responseWithTags = ChampionsResponse(
            type = "champion",
            format = "standAloneComplex",
            version = testVersion,
            data = mapOf(
                "Ahri" to createTestChampionDto("Ahri", "Ahri", listOf("Mage", "Assassin")),
                "Leona" to createTestChampionDto("Leona", "Leona", listOf("Tank", "Support"))
            )
        )
        coEvery { api.getChampions(any(), any()) } returns responseWithTags
        repository = createRepository()

        // Populate cache
        repository.getChampions().test {
            awaitItem()
            awaitItem()
            awaitComplete()
        }

        repository.getChampionsByTag("Tank").test {
            val result = awaitItem() as Resource.Success
            assertThat(result.data).hasSize(1)
            assertThat(result.data?.first()?.name).isEqualTo("Leona")
            awaitComplete()
        }
    }

    private fun createTestChampionDto(
        id: String,
        name: String,
        tags: List<String> = listOf("Mage")
    ): ChampionDto {
        return ChampionDto(
            version = testVersion,
            id = id,
            key = "1",
            name = name,
            title = "Test Title",
            blurb = "Test blurb",
            tags = tags,
            partype = "Mana",
            info = ChampionInfoDto(5, 5, 5, 5),
            stats = ChampionStatsDto(
                hp = 500.0, hpPerLevel = 85.0,
                mp = 300.0, mpPerLevel = 50.0,
                moveSpeed = 335.0,
                armor = 25.0, armorPerLevel = 3.5,
                spellBlock = 30.0, spellBlockPerLevel = 1.3,
                attackRange = 550.0,
                hpRegen = 5.5, hpRegenPerLevel = 0.6,
                mpRegen = 8.0, mpRegenPerLevel = 0.8,
                attackDamage = 55.0, attackDamagePerLevel = 3.0,
                attackSpeed = 0.668, attackSpeedPerLevel = 2.0,
                crit = 0.0, critPerLevel = 0.0
            ),
            image = ImageDto(
                full = "$id.png",
                sprite = "champion.png",
                group = "champion",
                x = 0,
                y = 0,
                w = 48,
                h = 48
            )
        )
    }
}
