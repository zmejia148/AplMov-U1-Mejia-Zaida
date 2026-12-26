package com.example.mesaya.domain.model

import java.time.LocalDateTime

data class Reserva(
    val id: Int,
    val restaurante: String,
    val fechaHora: LocalDateTime,
    val personas: Int
)