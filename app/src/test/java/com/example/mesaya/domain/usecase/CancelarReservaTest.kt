
package com.example.mesaya.domain.usecase

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.fake.FakeReservasRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDateTime

class CancelarReservaTest {

    private val ahora = LocalDateTime.of(
        2026, 12, 26, 10, 0
    )

    @Test
    fun cancelarReservaConMasDeDosHoras() {

        val repositorio = FakeReservasRepository()

        val reserva = repositorio.crearReserva(
            Reserva(
                id = 0,
                restaurante = "Restaurante A",
                fechaHora = ahora.plusHours(2)
                    .plusMinutes(1),
                personas = 4
            )
        )

        val cancelarReserva = CancelarReserva(
            repositorio,
            ahora = { ahora }
        )

        val resultado = cancelarReserva(reserva.id)

        assertTrue(resultado)

        assertNull(
            repositorio.obtenerPorId(reserva.id)
        )

        assertTrue(
            repositorio.obtenerReservas().isEmpty()
        )
    }

    @Test
    fun rechazarCancelacionConMenosDeDosHoras() {

        val repositorio = FakeReservasRepository()

        val reserva = repositorio.crearReserva(
            Reserva(
                id = 0,
                restaurante = "Restaurante B",
                fechaHora = ahora.plusHours(2)
                    .minusMinutes(1),
                personas = 2
            )
        )

        val cancelarReserva = CancelarReserva(
            repositorio,
            ahora = { ahora }
        )

        val resultado = runCatching {
            cancelarReserva(reserva.id)
        }

        assertTrue(
            resultado.exceptionOrNull()
                is IllegalArgumentException
        )

        assertEquals(
            reserva,
            repositorio.obtenerPorId(reserva.id)
        )
    }

    @Test
    fun rechazarCancelacionConExactamenteDosHoras() {

        val repositorio = FakeReservasRepository()

        val reserva = repositorio.crearReserva(
            Reserva(
                id = 0,
                restaurante = "Restaurante C",
                fechaHora = ahora.plusHours(2),
                personas = 3
            )
        )

        val cancelarReserva = CancelarReserva(
            repositorio,
            ahora = { ahora }
        )

        val resultado = runCatching {
            cancelarReserva(reserva.id)
        }

        assertTrue(
            resultado.exceptionOrNull()
                is IllegalArgumentException
        )

        assertEquals(
            reserva,
            repositorio.obtenerPorId(reserva.id)
        )
    }

    @Test
    fun rechazarCancelacionDeReservaInexistente() {

        val repositorio = FakeReservasRepository()

        val cancelarReserva = CancelarReserva(
            repositorio,
            ahora = { ahora }
        )

        val resultado = runCatching {
            cancelarReserva(999)
        }

        assertTrue(
            resultado.exceptionOrNull()
                is IllegalArgumentException
        )

        assertEquals(
            "La reserva no existe.",
            resultado.exceptionOrNull()?.message
        )

        assertTrue(
            repositorio.obtenerReservas().isEmpty()
        )
    }
}
