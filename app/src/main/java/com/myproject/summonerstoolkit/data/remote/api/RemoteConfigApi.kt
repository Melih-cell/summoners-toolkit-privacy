package com.myproject.summonerstoolkit.data.remote.api

import com.myproject.summonerstoolkit.data.remote.dto.RemoteAiConfigDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteConfigIndexDto
import com.myproject.summonerstoolkit.data.remote.dto.RemotePatchNotesDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteProBuildsDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteSynergyDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteTierListDto
import retrofit2.http.GET
import retrofit2.http.Url

/**
 * API for fetching remote config data.
 * Uses dynamic URLs to allow flexibility in hosting.
 */
interface RemoteConfigApi {

    @GET
    suspend fun getConfigIndex(@Url url: String): RemoteConfigIndexDto

    @GET
    suspend fun getPatchNotes(@Url url: String): RemotePatchNotesDto

    @GET
    suspend fun getTierList(@Url url: String): RemoteTierListDto

    @GET
    suspend fun getSynergyData(@Url url: String): RemoteSynergyDto

    @GET
    suspend fun getAiConfig(@Url url: String): RemoteAiConfigDto

    @GET
    suspend fun getProBuilds(@Url url: String): RemoteProBuildsDto
}
