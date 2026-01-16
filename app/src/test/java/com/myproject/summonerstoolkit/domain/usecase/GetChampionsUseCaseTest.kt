package com.myproject.summonerstoolkit.domain.usecase

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionInfo
import com.myproject.summonerstoolkit.domain.model.ChampionStats
import com.myproject.summonerstoolkit.domain.repository.ChampionRepository
import com.myproject.summonerstoolkit.util.Resource
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class GetChampionsUseCaseTest {

    private lateinit var useCase: GetChampionsUseCase
    private lateinit var repository: ChampionRepository

    private val testChampions = listOf(
        createTestChampion("Ahri", "Ahri"),
        createTestChampion("Yasuo", "Yasuo")
    )

    @Before
    fun setup() {
        repository = mockk()
    }

    @Test
    fun `invoke delegates to repository getChampions`() = runTest {
        every { repository.getChampions() } returns flowOf(Resource.Success(testChampions))
        useCase = GetChampionsUseCase(repository)

        useCase()

        verify { repository.getChampions() }
    }

    @Test
    fun `invoke returns success with champions from repository`() = runTest {
        every { repository.getChampions() } returns flowOf(Resource.Success(testChampions))
        useCase = GetChampionsUseCase(repository)

        useCase().test {
            val result = awaitItem()
            assertThat(result).isInstanceOf(Resource.Success::class.java)
            assertThat(result.data).hasSize(2)
            awaitComplete()
        }
    }

    @Test
    fun `invoke returns error from repository`() = runTest {
        every { repository.getChampions() } returns flowOf(Resource.Error("Network error"))
        useCase = GetChampionsUseCase(repository)

        useCase().test {
            val result = awaitItem()
            assertThat(result).isInstanceOf(Resource.Error::class.java)
            assertThat(result.message).isEqualTo("Network error")
            awaitComplete()
        }
    }

    private fun createTestChampion(id: String, name: String): Champion {
        return Champion(
            id = id,
            key = "1",
            name = name,
            title = "Test Title",
            blurb = "Test blurb",
            tags = listOf("Mage"),
            partype = "Mana",
            info = ChampionInfo(5, 5, 5, 5),
            stats = ChampionStats(
                hp = 500.0, hpPerLevel = 85.0,
                mp = 300.0, mpPerLevel = 50.0,
                moveSpeed = 335.0,
                armor = 25.0, armorPerLevel = 3.5,
                spellBlock = 30.0, spellBlockPerLevel = 1.3,
                attackRange = 550.0,
                hpRegen = 5.5, hpRegenPerLevel = 0.6,
                mpRegen = 8.0, mpRegenPerLevel = 0.8,
                attackDamage = 55.0, attackDamagePerLevel = 3.0,
                attackSpeed = 0.668, attackSpeedPerLevel = 2.0
            ),
            imageUrl = "https://test.com/$id.png"
        )
    }
}
