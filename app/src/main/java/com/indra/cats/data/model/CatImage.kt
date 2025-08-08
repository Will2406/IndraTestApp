package com.indra.cats.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CatImage(
    val id: String,
    val url: String,
    val width: Int,
    val height: Int
)