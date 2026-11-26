package com.maysasantos.carterinhadigital.app.di

import com.maysasantos.carterinhadigital.core.auth.SessionTokenStore
import com.maysasantos.carterinhadigital.feature.aluno.unidadescurriculares.domain.repository.UnidadeCurricularRepository
import com.maysasantos.carterinhadigital.feature.login.domain.repository.LoginRepository
import com.maysasantos.carterinhadigital.feature.professor.turmas.domain.repository.TurmaProfessorRepository
import com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.domain.repository.UnidadeCurricularProfessorRepository

interface AppContainer {
    val sessionTokenStore: SessionTokenStore
    val loginRepository: LoginRepository
    val unidadeCurricularRepository: UnidadeCurricularRepository
    val turmaProfessorRepository: TurmaProfessorRepository
    val unidadeCurricularProfessorRepository: UnidadeCurricularProfessorRepository
}
