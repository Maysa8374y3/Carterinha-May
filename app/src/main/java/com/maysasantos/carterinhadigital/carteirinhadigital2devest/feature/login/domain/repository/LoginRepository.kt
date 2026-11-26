package com.maysasantos.carterinhadigital.feature.login.domain.repository

import com.maysasantos.carterinhadigital.feature.login.domain.model.UsuarioLogado

interface LoginRepository {
    suspend fun login(login: String, senha: String): Result<UsuarioLogado>
}