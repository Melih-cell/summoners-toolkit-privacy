package com.myproject.summonerstoolkit.data.remote.dto

import com.google.gson.annotations.SerializedName

typealias RunesResponse = List<RunePathDto>

data class RunePathDto(
    @SerializedName("id") val id: Int,
    @SerializedName("key") val key: String,
    @SerializedName("icon") val icon: String,
    @SerializedName("name") val name: String,
    @SerializedName("slots") val slots: List<RuneSlotDto>
)

data class RuneSlotDto(
    @SerializedName("runes") val runes: List<RuneDto>
)

data class RuneDto(
    @SerializedName("id") val id: Int,
    @SerializedName("key") val key: String,
    @SerializedName("icon") val icon: String,
    @SerializedName("name") val name: String,
    @SerializedName("shortDesc") val shortDesc: String,
    @SerializedName("longDesc") val longDesc: String
)
