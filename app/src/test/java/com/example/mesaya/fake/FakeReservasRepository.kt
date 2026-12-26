
package com.example.mesaya.fake

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.domain.repository.ReservasRepository

class FakeReservasRepository : ReservasRepository {

    private val reservas = mutableListOf<Reserva>()

    private var siguienteId = 1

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
