package com.indra.cats.domain.model

data class CatDetail(
    val id: String,
    val imageUrl: String,
    val aspectRatio: Float,
    val breed: CatBreed?
)

data class CatBreed(
    val name: String,
    val temperament: String,
    val origin: String,
    val description: String,
    val lifeSpan: String
)
