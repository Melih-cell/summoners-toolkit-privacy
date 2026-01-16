package com.myproject.summonerstoolkit.domain.model

data class PatchNote(
    val version: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val url: String,
    val releaseDate: String,
    val highlights: List<PatchHighlight> = emptyList()
)

data class PatchHighlight(
    val type: HighlightType,
    val championName: String? = null,
    val championId: String? = null,
    val description: String
)

enum class HighlightType(val displayName: String, val emoji: String) {
    BUFF("Buff", "⬆️"),
    NERF("Nerf", "⬇️"),
    ADJUST("Adjust", "🔄"),
    NEW_CHAMPION("Yeni Şampiyon", "🆕"),
    REWORK("Rework", "🔧"),
    NEW_SKIN("Yeni Skin", "🎨"),
    BUGFIX("Bug Fix", "🐛"),
    SYSTEM("Sistem", "⚙️")
}
