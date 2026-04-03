package com.yatraplus.app

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class GeoCoderResponse(val results: List<GeoResult>)
data class GeoResult(val lat: Double, val lon: Double)

interface GeoCoderService {

    @GET("v1/geocode/search")
    suspend fun getCoordinates(
        @Query("text") place: String,
        @Query("format") format: String = "json",
        @Query("apiKey") apiKey: String = Config.GEOAPIFY_API_KEY
    ): GeoCoderResponse

    companion object {
        val instance: GeoCoderService by lazy {
            Retrofit.Builder()
                .baseUrl("https://api.geoapify.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(GeoCoderService::class.java)
        }
    }
}
