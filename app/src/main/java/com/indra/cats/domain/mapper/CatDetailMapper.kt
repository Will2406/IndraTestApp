package com.indra.cats.domain.mapper

import com.indra.cats.data.model.CatDetail as DataCatDetail
import com.indra.cats.data.model.Breed as DataBreed
import com.indra.cats.domain.model.CatDetail
import com.indra.cats.domain.model.CatBreed

fun DataCatDetail.toDomain(): CatDetail {
    return CatDetail(
        id = this.id,
        imageUrl = this.url,
        aspectRatio = this.width.toFloat() / this.height.toFloat(),
        breed = this.breeds?.firstOrNull()?.toDomain()
    )
}

fun DataBreed.toDomain(): CatBreed {
    return CatBreed(
        name = this.name,
        temperament = this.temperament ?: "",
        origin = this.origin ?: "",
        description = this.description ?: "",
        lifeSpan = this.life_span ?: ""
    )
}
