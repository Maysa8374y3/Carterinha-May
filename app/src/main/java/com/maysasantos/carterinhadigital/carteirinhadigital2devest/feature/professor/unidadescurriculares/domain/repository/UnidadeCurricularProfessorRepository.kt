package com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.domain.repository

import com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.domain.model.UnidadeCurricularProfessor

interface UnidadeCurricularProfessorRepository {
    suspend fun listar(): Result<List<UnidadeCurricularProfessor>>
}