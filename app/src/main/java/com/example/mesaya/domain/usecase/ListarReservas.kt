package com.example.mesaya.domain.usecase

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.domain.repository.ReservasRepository

class ListarReservas(
    private val repositorio: ReservasRepository
) {
    operator fun invoke(): List<Reserva> {
        return repositorio.obtenerReservas()
            .sortedBy { it.fechaHora }
    }
}