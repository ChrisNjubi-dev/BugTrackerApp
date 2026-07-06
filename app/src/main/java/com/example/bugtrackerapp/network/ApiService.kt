package com.example.bugtrackerapp.network

import com.example.bugtrackerapp.data.Issue
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("issues")
    suspend fun getIssues(): Response<List<Issue>>

    @POST("issues")
    suspend fun createIssue(
        @Body issue: Issue
    ): Response<Issue>

    @PUT("issues/{id}")
    suspend fun updateIssue(
        @Path("id") id: Int,
        @Body issue: Issue
    ): Response<Issue>

    @DELETE("issues/{id}")
    suspend fun deleteIssue(
        @Path("id") id: Int
    ): Response<Unit>

}