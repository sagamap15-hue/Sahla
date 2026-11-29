package com.example.data

import androidx.annotation.DrawableRes

enum class AccentTone {
    PINK,
    GREEN,
}

data class SkillItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val highlights: List<String>,
    val accentTone: AccentTone,
)

data class ArtworkItem(
    val id: String,
    val title: String,
    val medium: String,
    val description: String,
    @DrawableRes val drawableRes: Int,
    val tags: List<String>,
    val accentTone: AccentTone,
)

data class PortfolioData(
    val skills: List<SkillItem>,
    val artworks: List<ArtworkItem>,
)
