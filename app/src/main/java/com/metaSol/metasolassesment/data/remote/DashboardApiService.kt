package com.metaSol.metasolassesment.data.remote

import retrofit2.http.GET

interface DashboardApiService {
    @GET("dashboard") // This is a placeholder, user can provide the real endpoint
    suspend fun getDashboardData(): DashboardResponseDto
}
