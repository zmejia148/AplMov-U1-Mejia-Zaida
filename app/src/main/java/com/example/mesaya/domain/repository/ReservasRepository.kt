package com.example.mesaya.domain.repository

import com.example.mesaya.domain.model.Reserva

interface ReservasRepository {

    fun obtenerReservas(): List<Reserva>

    fun obtenerPorId(id: Int): Reserva?

    fun crearReserva(reserva: Reserva): Reserva

    fun cancelarReserva(id: Int): Boolean
}