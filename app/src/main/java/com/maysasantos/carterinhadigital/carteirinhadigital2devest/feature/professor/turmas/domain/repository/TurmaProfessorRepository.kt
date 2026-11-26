package com.maysasantos.carterinhadigital.feature.professor.turmas.domain.repository

import com.maysasantos.carterinhadigital.feature.professor.turmas.domain.model.TurmaProfessor

interface TurmaProfessorRepository {
    suspend fun listar(): Result<List<TurmaProfessor>>
}
