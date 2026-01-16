package com.myproject.summonerstoolkit.data.remote.api

import com.myproject.summonerstoolkit.data.remote.dto.ChampionDetailResponse
import com.myproject.summonerstoolkit.data.remote.dto.ChampionsResponse
import com.myproject.summonerstoolkit.data.remote.dto.ItemsResponse
import com.myproject.summonerstoolkit.data.remote.dto.RunesResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface DataDragonApi {

    @GET("api/versions.json")
    suspend fun getVersions(): List<String>

    @GET("cdn/{version}/data/{language}/champion.json")
    suspend fun getChampions(
        @Path("version") version: String,
        @Path("language") language: String = "tr_TR"
    ): ChampionsResponse

    @GET("cdn/{version}/data/{language}/champion/{championId}.json")
    suspend fun getChampionDetail(
        @Path("version") version: String,
        @Path("championId") championId: String,
        @Path("language") language: String = "tr_TR"
    ): ChampionDetailResponse

    @GET("cdn/{version}/data/{language}/item.json")
    suspend fun getItems(
        @Path("version") version: String,
        @Path("language") language: String = "tr_TR"
    ): ItemsResponse

    @GET("cdn/{version}/data/{language}/runesReforged.json")
    suspend fun getRunes(
        @Path("version") version: String,
        @Path("language") language: String = "tr_TR"
    ): RunesResponse
}
