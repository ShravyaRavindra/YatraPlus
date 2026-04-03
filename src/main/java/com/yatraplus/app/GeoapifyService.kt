package com.yatraplus.app

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface GeoapifyService {

    @GET("v2/places")
    suspend fun getNearbyPlaces(
        @Query("categories") categories: String,
        @Query("filter") filter: String,  // circle:lat,lon,radius
        @Query("bias") bias: String,      // proximity:lat,lon
        @Query("limit") limit: Int = 20,
        @Query("apiKey") apiKey: String = Config.GEOAPIFY_API_KEY
    ): GeoapifyResponse

    companion object {
        val instance: GeoapifyService by lazy {
            Retrofit.Builder()
                .baseUrl("https://api.geoapify.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(GeoapifyService::class.java)
        }
    }
}
