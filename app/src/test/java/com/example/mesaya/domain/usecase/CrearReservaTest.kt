
package com.example.mesaya.domain.usecase

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.fake.FakeReservasRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDateTime

class CrearReservaTest {

    private val ahora = LocalDateTime.of(
        2026, 12, 26, 10, 0
    )

    @Test
    fun crearReservaValida() {

        val repositorio = FakeReservasRepository()

        val crearReserva = CrearReserva(
            repositorio,
            ahora = { ahora }
        )

        val reserva = Reserva(
            id = 0,
            restaurante = "La Terraza de Quito",
            fechaHora = ahora.plusHours(5),
            personas = 4
        )

        val resultado = crearReserva(reserva)

        assertTrue(resultado.id > 0)

        assertEquals(
            "La Terraza de Quito",
            resultado.restaurante
        )

        assertEquals(4, resultado.personas)

        assertEquals(
            listOf(resultado),
            repositorio.obtenerReservas()
        )
    }

    @Test
    fun rechazarReservaConCeroPersonas() {

        val repositorio = FakeReservasRepository()

        val crearReserva = CrearReserva(
            repositorio,
            ahora = { ahora }
        )

        val reserva = Reserva(
            id = 0,
            restaurante = "Restaurante de prueba",
            fechaHora = ahora.plusHours(5),
            personas = 0
        )

        val resultado = runCatching {
            crearReserva(reserva)
        }

        assertTrue(
            resultado.exceptionOrNull()
                is IllegalArgumentException
        )

        assertTrue(
            repositorio.obtenerReservas().isEmpty()
        )
    }

    @Test
    fun rechazarReservaConFechaPasada() {

        val repositorio = FakeReservasRepository()

        val crearReserva = CrearReserva(
            repositorio,
            ahora = { ahora }
        )

        val reserva = Reserva(
            id = 0,
            restaurante = "Restaurante de prueba",
            fechaHora = ahora.minusDays(1),
            personas = 3
        )

        val resultado = runCatching {
            crearReserva(reserva)
        }

        assertTrue(
            resultado.exceptionOrNull()
                is IllegalArgumentException
        )

        assertTrue(
            repositorio.obtenerReservas().isEmpty()
        )
    }
}
