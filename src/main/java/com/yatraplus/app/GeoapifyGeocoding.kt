package com.yatraplus.app

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface GeoapifyGeocoding {

    @GET("v1/geocode/search")
    suspend fun getCoordinates(
        @Query("text") place: String,
        @Query("apiKey") apiKey: String = Config.GEOAPIFY_API_KEY
    ): GeocodingResponse

    companion object {
        val instance: GeoapifyGeocoding by lazy {
            Retrofit.Builder()
                .baseUrl("https://api.geoapify.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(GeoapifyGeocoding::class.java)
        }
    }
}

data class GeocodingResponse(
    val results: List<GeocodingResult>
)

data class GeocodingResult(
    val lat: Double,
    val lon: Double
)
