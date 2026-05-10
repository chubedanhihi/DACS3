package com.example.dacs3.data.remote

import com.example.dacs3.data.model.AuthResponse
import com.example.dacs3.data.model.LoginRequest
import com.example.dacs3.data.model.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
}