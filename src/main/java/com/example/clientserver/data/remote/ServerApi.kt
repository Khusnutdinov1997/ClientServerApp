package com.example.clientserver.data.remote

import com.example.clientserver.domain.model.ApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ServerApi {
    @GET("/heroes/all")
    suspend fun getAllHeroes(
        @Query("page") page: Int = 1
    ): ApiResponse
    @GET("/search/hero")
    suspend fun searchHero(
        @Query("name") name: String
    ): ApiResponse
}