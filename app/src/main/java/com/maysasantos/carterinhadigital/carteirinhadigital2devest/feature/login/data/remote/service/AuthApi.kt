package com.maysasantos.carterinhadigital.feature.login.data.remote.service

import com.maysasantos.carterinhadigital.feature.login.data.remote.dto.LoginRequestDto
import com.maysasantos.carterinhadigital.feature.login.data.remote.dto.LoginResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body body: LoginRequestDto): LoginResponseDto
}
