package com.example.mesaya.domain.usecase

import com.example.mesaya.domain.repository.ReservasRepository
import java.time.LocalDateTime

class CancelarReserva(
    private val repositorio: ReservasRepository,
    private val ahora: () -> LocalDateTime = {
        LocalDateTime.now()
    }
) {
    operator fun invoke(id: Int): Boolean {

        val reserva = repositorio.obtenerPorId(id)
            ?: throw IllegalArgumentException(
                "La reserva no existe."
            )

        val limite = ahora().plusHours(2)

        require(reserva.fechaHora.isAfter(limite)) {
            "Solo se puede cancelar con más de dos horas de anticipación."
        }

        return repositorio.cancelarReserva(id)
    }
}