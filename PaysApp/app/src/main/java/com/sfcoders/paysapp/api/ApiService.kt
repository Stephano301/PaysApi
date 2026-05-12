package com.sfcoders.paysapp.api

import com.sfcoders.paysapp.model.Pays
import retrofit2.http.*

interface ApiService {

    @GET("pays")
    suspend fun getPays(): List<Pays>

    @GET("pays/{id}")
    suspend fun getPaysById(@Path("id") id: Int): Pays

    @POST("pays")
    suspend fun createPays(@Body pays: Pays): Pays

    @PUT("pays/{id}")
    suspend fun updatePays(@Path("id") id: Int, @Body pays: Pays): Pays

    @DELETE("pays/{id}")
    suspend fun deletePays(@Path("id") id: Int)
}