package com.maysasantos.carterinhadigital.app.di

import com.maysasantos.carterinhadigital.core.auth.SessionTokenStore
import com.maysasantos.carterinhadigital.core.network.NetworkClient
import com.maysasantos.carterinhadigital.feature.aluno.unidadescurriculares.data.remote.service.UnidadeCurricularApi
import com.maysasantos.carterinhadigital.feature.aluno.unidadescurriculares.data.repository.ApiUnidadeCurricularRepositoryImpl
import com.maysasantos.carterinhadigital.feature.aluno.unidadescurriculares.domain.repository.UnidadeCurricularRepository
import com.maysasantos.carterinhadigital.feature.login.data.remote.service.AuthApi
import com.maysasantos.carterinhadigital.feature.login.data.repository.ApiLoginRepositoryImpl
import com.maysasantos.carterinhadigital.feature.login.data.repository.FakeAuthRepository
import com.maysasantos.carterinhadigital.feature.login.domain.repository.LoginRepository
import com.maysasantos.carterinhadigital.feature.professor.turmas.data.remote.service.TurmaProfessorApi
import com.maysasantos.carterinhadigital.feature.professor.turmas.data.repository.ApiTurmaProfessorRepositoryImpl
import com.maysasantos.carterinhadigital.feature.professor.turmas.domain.repository.TurmaProfessorRepository
import com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.data.remote.service.UnidadeCurricularProfessorApi
import com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.data.repository.ApiUnidadeCurricularProfessorRepositoryImpl
import com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.domain.repository.UnidadeCurricularProfessorRepository

class DefaultAppContainer : AppContainer {
    override val sessionTokenStore: SessionTokenStore = SessionTokenStore()
    private val networkClient = NetworkClient(
        baseUrl = BASE_URL,
        sessionTokenStore = sessionTokenStore
    )

    private val authApi: AuthApi by lazy {
        networkClient.createPublic(AuthApi::class.java)
    }

    private val unidadeCurricularApi: UnidadeCurricularApi by lazy {
        networkClient.createAuthenticated(UnidadeCurricularApi::class.java)
    }

    private val turmaProfessorApi: TurmaProfessorApi by lazy {
        networkClient.createAuthenticated(TurmaProfessorApi::class.java)
    }
    private val unidadeCurricularProfessorApi: UnidadeCurricularProfessorApi by lazy {
        networkClient.createAuthenticated(UnidadeCurricularProfessorApi::class.java)
    }
    override val turmaProfessorRepository: TurmaProfessorRepository by lazy {
        ApiTurmaProfessorRepositoryImpl(turmaProfessorApi)
    }
    override val unidadeCurricularProfessorRepository: UnidadeCurricularProfessorRepository by lazy {
        ApiUnidadeCurricularProfessorRepositoryImpl(unidadeCurricularProfessorApi)
    }
    override val loginRepository: LoginRepository by lazy {
        if (USE_FAKE_LOGIN_REPOSITORY) {
            FakeAuthRepository()
        } else {
            ApiLoginRepositoryImpl(api = authApi)
        }
    }
    override val unidadeCurricularRepository: UnidadeCurricularRepository by lazy {
        ApiUnidadeCurricularRepositoryImpl(api = unidadeCurricularApi)
    }

    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080/"
        private const val USE_FAKE_LOGIN_REPOSITORY = false
    }
}