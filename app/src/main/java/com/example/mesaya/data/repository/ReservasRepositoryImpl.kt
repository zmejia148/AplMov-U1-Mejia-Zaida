package com.example.mesaya.data.repository

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.domain.repository.ReservasRepository
import java.time.LocalDateTime

class ReservasRepositoryImpl : ReservasRepository {

    private val reservas = mutableListOf<Reserva>()

    private var siguienteId = 1

    init {
        val ahora = LocalDateTime.now()

        crearReserva(
            Reserva(
                id = 0,
                restaurante = "La Casa del Sabor",
                fechaHora = ahora.plusHours(5),
                personas = 4
            )
        )

        crearReserva(
            Reserva(
                id = 0,
                restaurante = "Sabores del Ecuador",
                fechaHora = ahora.plusHours(1),
                personas = 2
            )
        )

        crearReserva(
            Reserva(
                id = 0,
                restaurante = "Terraza Gourmet",
                fechaHora = ahora.plusDays(1),
                personas = 6
            )
        )
    }

    override fun obtenerReservas(): List<Reserva> {
        return reservas.toList()
    }

    override fun obtenerPorId(id: Int): Reserva? {
        return reservas.find { it.id == id }
    }

    override fun crearReserva(reserva: Reserva): Reserva {
        val nuevaReserva = reserva.copy(
            id = siguienteId++
        )

        reservas.add(nuevaReserva)

        return nuevaReserva
    }

    override fun cancelarReserva(id: Int): Boolean {
        return reservas.removeAll { it.id == id }
    }
}