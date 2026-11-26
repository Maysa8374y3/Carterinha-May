package com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.presentation

import com.maysasantos.carterinhadigital.feature.professor.unidadescurriculares.domain.model.UnidadeCurricularProfessor

data class UnidadesCurricularesProfessorUiState(val isLoading: Boolean = false, val unidades: List<UnidadeCurricularProfessor> = emptyList(), val errorMessage: String? = null)
