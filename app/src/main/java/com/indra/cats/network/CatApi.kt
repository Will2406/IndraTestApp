package com.indra.cats.network

import com.indra.cats.data.model.CatImage
import com.indra.cats.data.model.CatDetail
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CatApi {

    @GET("images/search")
    suspend fun getCatImages(
        @Query("limit") limit: Int = 10
    ): List<CatImage>
    
    @GET("images/{id}")
    suspend fun getCatDetail(
        @Path("id") id: String
    ): CatDetail
    
}
