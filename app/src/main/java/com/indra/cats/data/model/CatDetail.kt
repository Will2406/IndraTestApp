package com.indra.cats.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CatDetail(
    val id: String,
    val url: String,
    val width: Int,
    val height: Int,
    val breeds: List<Breed>? = null
)

@JsonClass(generateAdapter = true)
data class Breed(
    val id: String,
    val name: String,
    val temperament: String? = null,
    val origin: String? = null,
    val description: String? = null,
    val life_span: String? = null
)
