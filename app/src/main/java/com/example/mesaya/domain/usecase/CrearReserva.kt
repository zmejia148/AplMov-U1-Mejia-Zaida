package com.example.mesaya.domain.usecase

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.domain.repository.ReservasRepository
import java.time.LocalDateTime

class CrearReserva(
    private val repositorio: ReservasRepository,
    private val ahora: () -> LocalDateTime = {
        LocalDateTime.now()
    }
) {
    operator fun invoke(reserva: Reserva): Reserva {

        require(reserva.restaurante.isNotBlank()) {
            "El nombre del restaurante es obligatorio."
        }

        require(reserva.fechaHora.isAfter(ahora())) {
            "La fecha y hora deben ser futuras."
        }

        require(reserva.personas > 0) {
            "La cantidad de personas debe ser mayor que cero."
        }

        return repositorio.crearReserva(
            reserva.copy(
                restaurante = reserva.restaurante.trim()
            )
        )
    }
}