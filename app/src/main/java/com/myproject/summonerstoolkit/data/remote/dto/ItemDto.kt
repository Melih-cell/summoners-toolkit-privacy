package com.myproject.summonerstoolkit.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ItemsResponse(
    @SerializedName("type") val type: String,
    @SerializedName("version") val version: String,
    @SerializedName("data") val data: Map<String, ItemDto>
)

data class ItemDto(
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String,
    @SerializedName("colloq") val colloq: String,
    @SerializedName("plaintext") val plaintext: String,
    @SerializedName("into") val into: List<String>?,
    @SerializedName("from") val from: List<String>?,
    @SerializedName("image") val image: ImageDto,
    @SerializedName("gold") val gold: ItemGoldDto,
    @SerializedName("tags") val tags: List<String>,
    @SerializedName("maps") val maps: Map<String, Boolean>,
    @SerializedName("stats") val stats: Map<String, Double>
)

data class ItemGoldDto(
    @SerializedName("base") val base: Int,
    @SerializedName("purchasable") val purchasable: Boolean,
    @SerializedName("total") val total: Int,
    @SerializedName("sell") val sell: Int
)
