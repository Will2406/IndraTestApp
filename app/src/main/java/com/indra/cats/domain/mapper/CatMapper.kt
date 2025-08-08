package com.indra.cats.domain.mapper

import com.indra.cats.data.model.CatImage
import com.indra.cats.domain.model.Cat

fun CatImage.toDomain(): Cat {
    return Cat(
        id = this.id,
        imageUrl = this.url,
        aspectRatio = this.width.toFloat() / this.height.toFloat()
    )
}

fun List<CatImage>.toDomain(): List<Cat> = map { it.toDomain() }
