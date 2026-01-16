package com.myproject.summonerstoolkit.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.myproject.summonerstoolkit.BuildConfig
import com.myproject.summonerstoolkit.data.remote.api.DataDragonApi
import com.myproject.summonerstoolkit.data.remote.api.RemoteConfigApi
import com.myproject.summonerstoolkit.util.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder()
            .setLenient()
            .create()
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BASIC
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient, gson: Gson): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.DATA_DRAGON_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    @Provides
    @Singleton
    fun provideDataDragonApi(retrofit: Retrofit): DataDragonApi {
        return retrofit.create(DataDragonApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRemoteConfigApi(retrofit: Retrofit): RemoteConfigApi {
        return retrofit.create(RemoteConfigApi::class.java)
    }
}
