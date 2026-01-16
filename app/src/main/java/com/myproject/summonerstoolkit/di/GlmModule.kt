package com.myproject.summonerstoolkit.di

import com.myproject.summonerstoolkit.BuildConfig
import com.myproject.summonerstoolkit.data.remote.api.GlmApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object GlmModule {

    @Provides
    @Singleton
    @Named("GlmOkHttpClient")
    fun provideGlmOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BASIC
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("GlmRetrofit")
    fun provideGlmRetrofit(
        @Named("GlmOkHttpClient") okHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(GlmApi.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideGlmApi(
        @Named("GlmRetrofit") retrofit: Retrofit
    ): GlmApi {
        return retrofit.create(GlmApi::class.java)
    }

    @Provides
    @Singleton
    @Named("GlmApiKey")
    fun provideGlmApiKey(): String {
        return BuildConfig.GLM_API_KEY
    }
}
