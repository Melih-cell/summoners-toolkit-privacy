package com.myproject.summonerstoolkit.domain.model

data class RunePath(
    val id: Int,
    val key: String,
    val name: String,
    val icon: String,
    val iconUrl: String,
    val slots: List<RuneSlot>
)

data class RuneSlot(
    val runes: List<Rune>
)

data class Rune(
    val id: Int,
    val key: String,
    val name: String,
    val shortDesc: String,
    val longDesc: String,
    val iconUrl: String
)

enum class RunePathType(val displayName: String, val key: String) {
    PRECISION("Hassasiyet", "Precision"),
    DOMINATION("Hakimiyet", "Domination"),
    SORCERY("Büyücülük", "Sorcery"),
    RESOLVE("Kararlılık", "Resolve"),
    INSPIRATION("İlham", "Inspiration")
}
