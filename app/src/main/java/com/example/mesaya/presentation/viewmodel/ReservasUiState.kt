package com.example.mesaya.presentation.viewmodel

import com.example.mesaya.domain.model.Reserva

data class ReservasUiState(
    val reservas: List<Reserva> = emptyList(),
    val mensaje: String? = null,
    val esError: Boolean = false
)