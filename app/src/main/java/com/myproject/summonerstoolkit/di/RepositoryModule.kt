package com.myproject.summonerstoolkit.di

import com.myproject.summonerstoolkit.data.repository.AchievementRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.ChampionRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.ChatLimitRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.ChatRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.CounterRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.DailyRewardRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.FavoriteRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.ItemRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.PatchNotesRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.ProBuildsRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.RuneRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.SubscriptionRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.TierListRepositoryImpl
import com.myproject.summonerstoolkit.data.repository.VersionRepositoryImpl
import com.myproject.summonerstoolkit.domain.repository.AchievementRepository
import com.myproject.summonerstoolkit.domain.repository.ChampionRepository
import com.myproject.summonerstoolkit.domain.repository.ChatLimitRepository
import com.myproject.summonerstoolkit.domain.repository.ChatRepository
import com.myproject.summonerstoolkit.domain.repository.CounterRepository
import com.myproject.summonerstoolkit.domain.repository.DailyRewardRepository
import com.myproject.summonerstoolkit.domain.repository.FavoriteRepository
import com.myproject.summonerstoolkit.domain.repository.ItemRepository
import com.myproject.summonerstoolkit.domain.repository.PatchNotesRepository
import com.myproject.summonerstoolkit.domain.repository.ProBuildsRepository
import com.myproject.summonerstoolkit.domain.repository.RuneRepository
import com.myproject.summonerstoolkit.domain.repository.SubscriptionRepository
import com.myproject.summonerstoolkit.domain.repository.TierListRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindVersionRepository(
        versionRepositoryImpl: VersionRepositoryImpl
    ): VersionRepository

    @Binds
    @Singleton
    abstract fun bindChampionRepository(
        championRepositoryImpl: ChampionRepositoryImpl
    ): ChampionRepository

    @Binds
    @Singleton
    abstract fun bindItemRepository(
        itemRepositoryImpl: ItemRepositoryImpl
    ): ItemRepository

    @Binds
    @Singleton
    abstract fun bindRuneRepository(
        runeRepositoryImpl: RuneRepositoryImpl
    ): RuneRepository

    @Binds
    @Singleton
    abstract fun bindFavoriteRepository(
        favoriteRepositoryImpl: FavoriteRepositoryImpl
    ): FavoriteRepository

    @Binds
    @Singleton
    abstract fun bindChatRepository(
        chatRepositoryImpl: ChatRepositoryImpl
    ): ChatRepository

    @Binds
    @Singleton
    abstract fun bindPatchNotesRepository(
        patchNotesRepositoryImpl: PatchNotesRepositoryImpl
    ): PatchNotesRepository

    @Binds
    @Singleton
    abstract fun bindTierListRepository(
        tierListRepositoryImpl: TierListRepositoryImpl
    ): TierListRepository

    // Monetization Repositories
    @Binds
    @Singleton
    abstract fun bindSubscriptionRepository(
        subscriptionRepositoryImpl: SubscriptionRepositoryImpl
    ): SubscriptionRepository

    @Binds
    @Singleton
    abstract fun bindChatLimitRepository(
        chatLimitRepositoryImpl: ChatLimitRepositoryImpl
    ): ChatLimitRepository

    @Binds
    @Singleton
    abstract fun bindCounterRepository(
        counterRepositoryImpl: CounterRepositoryImpl
    ): CounterRepository

    @Binds
    @Singleton
    abstract fun bindDailyRewardRepository(
        dailyRewardRepositoryImpl: DailyRewardRepositoryImpl
    ): DailyRewardRepository

    @Binds
    @Singleton
    abstract fun bindProBuildsRepository(
        proBuildsRepositoryImpl: ProBuildsRepositoryImpl
    ): ProBuildsRepository

    @Binds
    @Singleton
    abstract fun bindAchievementRepository(
        achievementRepositoryImpl: AchievementRepositoryImpl
    ): AchievementRepository
}
