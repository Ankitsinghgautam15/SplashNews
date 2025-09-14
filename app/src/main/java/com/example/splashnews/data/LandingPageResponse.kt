package com.example.splashnews.data

import androidx.annotation.DrawableRes
import com.example.splashnews.R

data class LandingPageResponse(
    val title: String,
    val description: String,
    @DrawableRes val image: Int,
)

val response = listOf<LandingPageResponse>(
    LandingPageResponse(
        title = "Breaking News",
        image = R.drawable.food,
        description = "Lorem ipsum dolor sit et tincidunt augue quam a justo"
    ),
    LandingPageResponse(
        title = "Top Headlines",
        description = "Stay informed with curated stories.",
        image = R.drawable.bike
    ),
    LandingPageResponse(
        title = "World Watch",
        description = "In-depth coverage from around the globe.",
        image = R.drawable.tsunami
    )
)