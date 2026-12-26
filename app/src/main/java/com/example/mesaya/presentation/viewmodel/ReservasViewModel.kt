package com.example.mesaya.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.domain.repository.ReservasRepository
import com.example.mesaya.domain.usecase.ListarReservas
import com.example.mesaya.domain.usecase.CrearReserva
import com.example.mesaya.domain.usecase.CancelarReserva
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime

class ReservasViewModel(
    repositorio: ReservasRepository
) : ViewModel() {

    private val listarReservas = ListarReservas(repositorio)
    private val crearReserva = CrearReserva(repositorio)
    private val cancelarReserva = CancelarReserva(repositorio)

    private val _uiState = MutableStateFlow(ReservasUiState())

    val uiState: StateFlow<ReservasUiState> =
        _uiState.asStateFlow()

    init {
        cargarReservas()
    }

    fun cargarReservas() {
        _uiState.update {
            it.copy(
                reservas = listarReservas()
            )
        }
    }

    fun registrarReserva(
        restaurante: String,
        fechaHora: LocalDateTime,
        personas: Int
    ) {
        try {
            val reserva = Reserva(
                id = 0,
                restaurante = restaurante,
                fechaHora = fechaHora,
                personas = personas
            )

            crearReserva(reserva)

            _uiState.update {
                it.copy(
                    reservas = listarReservas(),
                    mensaje = "Reserva creada correctamente.",
                    esError = false
                )
            }

        } catch (e: IllegalArgumentException) {
            mostrarError(
                e.message ?: "No se pudo crear la reserva."
            )
        }
    }

    fun eliminarReserva(id: Int) {
        try {
            val resultado = cancelarReserva(id)

            if (resultado) {
                _uiState.update {
                    it.copy(
                        reservas = listarReservas(),
                        mensaje = "Reserva cancelada correctamente.",
                        esError = false
                    )
                }
            } else {
                mostrarError("No se pudo cancelar la reserva.")
            }

        } catch (e: IllegalArgumentException) {
            mostrarError(
                e.message ?: "Cancelacion no permitida."
            )
        }
    }

    private fun mostrarError(mensaje: String) {
        _uiState.update {
            it.copy(
                mensaje = mensaje,
                esError = true
            )
        }
    }

    fun limpiarMensaje() {
        _uiState.update {
            it.copy(
                mensaje = null,
                esError = false
            )
        }
    }
}