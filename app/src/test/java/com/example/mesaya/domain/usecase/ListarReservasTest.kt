
package com.example.mesaya.domain.usecase

import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.fake.FakeReservasRepository
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class ListarReservasTest {

    @Test
    fun listarReservasOrdenadasPorFecha() {

        val repositorio = FakeReservasRepository()

        val ahora = LocalDateTime.of(
            2026, 12, 26, 10, 0
        )

        val reservaTardia = repositorio.crearReserva(
            Reserva(
                id = 0,
                restaurante = "Restaurante A",
                fechaHora = ahora.plusHours(5),
                personas = 4
            )
        )

        val reservaTemprana = repositorio.crearReserva(
            Reserva(
                id = 0,
                restaurante = "Restaurante B",
                fechaHora = ahora.plusHours(3),
                personas = 2
            )
        )

        val listarReservas = ListarReservas(repositorio)

        val resultado = listarReservas()

        assertEquals(2, resultado.size)

        assertEquals(
            reservaTemprana,
            resultado[0]
        )

        assertEquals(
            reservaTardia,
            resultado[1]
        )
    }
}
