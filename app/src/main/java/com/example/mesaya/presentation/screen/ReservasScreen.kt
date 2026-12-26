
package com.example.mesaya.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mesaya.domain.model.Reserva
import com.example.mesaya.presentation.viewmodel.ReservasViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

private val Fondo = Color(0xFF121018)
private val Encabezado = Color(0xFF1C1529)
private val Tarjeta = Color(0xFF211B2E)
private val VioletaPrincipal = Color(0xFF7C3AED)
private val Lavanda = Color(0xFFD8B4FE)
private val TextoSecundario = Color(0xFFD7CFE2)
private val TextoSuave = Color(0xFFB8AFC7)
private val Rojo = Color(0xFFFCA5A5)

@Composable
fun ReservasScreen(
    viewModel: ReservasViewModel
) {
    val estado by viewModel.uiState.collectAsState()

    var mostrarFormulario by rememberSaveable {
        mutableStateOf(false)
    }

    Scaffold(
        containerColor = Fondo,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Encabezado)
                    .statusBarsPadding()
                    .padding(24.dp)
            ) {
                Text(
                    text = "MesaYa",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Tu mesa, en el momento perfecto.",
                    color = Lavanda,
                    fontSize = 14.sp
                )
            }
        }
    ) { paddingInterno ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Mis reservas",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = Lavanda
                        )

                        Text(
                            text = "${estado.reservas.size} reservas registradas",
                            color = TextoSuave,
                            fontSize = 13.sp
                        )
                    }

                    Button(
                        onClick = {
                            viewModel.limpiarMensaje()
                            mostrarFormulario = true
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VioletaPrincipal,
                            contentColor = Color.White
                        )
                    ) {
                        Text("+ Nueva")
                    }
                }
            }

            estado.mensaje?.let { mensaje ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (estado.esError)
                                Color(0xFF45232D)
                            else
                                Color(0xFF302044)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = mensaje,
                                color = if (estado.esError)
                                    Rojo
                                else
                                    Lavanda
                            )

                            TextButton(
                                onClick = {
                                    viewModel.limpiarMensaje()
                                }
                            ) {
                                Text(
                                    text = "Cerrar",
                                    color = Lavanda
                                )
                            }
                        }
                    }
                }
            }

            if (estado.reservas.isEmpty()) {
                item {
                    Text(
                        text = "No existen reservas registradas.",
                        color = TextoSecundario,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            items(
                items = estado.reservas,
                key = { it.id }
            ) { reserva ->

                ReservaCard(
                    reserva = reserva,
                    onCancelar = {
                        viewModel.eliminarReserva(reserva.id)
                    }
                )
            }
        }
    }

    if (mostrarFormulario) {
        FormularioReserva(
            onCerrar = {
                mostrarFormulario = false
            },
            errorDominio = if (estado.esError)
                estado.mensaje
            else
                null,
            onGuardar = { restaurante, fechaHora, personas ->

                viewModel.registrarReserva(
                    restaurante,
                    fechaHora,
                    personas
                )

                if (!viewModel.uiState.value.esError) {
                    mostrarFormulario = false
                }
            }
        )
    }
}

@Composable
private fun ReservaCard(
    reserva: Reserva,
    onCancelar: () -> Unit
) {
    val formato = remember {
        DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm")
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Tarjeta
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = reserva.restaurante,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Lavanda
            )

            Text(
                text = "Reserva #${reserva.id}",
                fontSize = 12.sp,
                color = TextoSuave
            )

            HorizontalDivider(
                color = Color(0xFF392C4E)
            )

            Text(
                text = "Fecha: ${reserva.fechaHora.format(formato)}",
                color = TextoSecundario
            )

            Text(
                text = "Personas: ${reserva.personas}",
                color = TextoSecundario
            )

            OutlinedButton(
                onClick = onCancelar,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Rojo
                )
            ) {
                Text("Cancelar reserva")
            }
        }
    }
}

@Composable
private fun FormularioReserva(
    onCerrar: () -> Unit,
    errorDominio: String?,
    onGuardar: (String, LocalDateTime, Int) -> Unit
) {
    var restaurante by rememberSaveable {
        mutableStateOf("")
    }

    var fecha by rememberSaveable {
        mutableStateOf("")
    }

    var hora by rememberSaveable {
        mutableStateOf("")
    }

    var personas by rememberSaveable {
        mutableStateOf("")
    }

    var error by rememberSaveable {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onCerrar,
        containerColor = Tarjeta,
        title = {
            Text(
                text = "Nueva reserva",
                color = Lavanda,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(
                    rememberScrollState()
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = restaurante,
                    onValueChange = { restaurante = it },
                    label = { Text("Restaurante") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha (AAAA-MM-DD)") },
                    placeholder = {
                        Text(
                            LocalDateTime.now()
                                .plusDays(1)
                                .toLocalDate()
                                .toString()
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = hora,
                    onValueChange = { hora = it },
                    label = { Text("Hora (HH:mm)") },
                    placeholder = { Text("19:00") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = personas,
                    onValueChange = { personas = it },
                    label = { Text("Cantidad de personas") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (error.isNotBlank()) {
                    Text(
                        text = error,
                        color = Rojo,
                        fontSize = 13.sp
                    )
                } else if (errorDominio != null) {
                    Text(
                        text = errorDominio,
                        color = Rojo,
                        fontSize = 13.sp
                    )
                }
            }
        },
        confirmButton = {
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = VioletaPrincipal,
                    contentColor = Color.White
                ),
                onClick = {
                    val cantidad = personas.toIntOrNull()

                    if (restaurante.isBlank()) {
                        error = "Ingresa el restaurante."

                    } else if (cantidad == null || cantidad <= 0) {
                        error = "Ingresa una cantidad válida."

                    } else {
                        try {
                            val fechaHora = LocalDateTime.parse(
                                "${fecha.trim()}T${hora.trim()}"
                            )

                            if (!fechaHora.isAfter(LocalDateTime.now())) {
                                error = "La fecha y hora deben ser futuras."

                            } else {
                                error = ""

                                onGuardar(
                                    restaurante,
                                    fechaHora,
                                    cantidad
                                )
                            }

                        } catch (e: DateTimeParseException) {
                            error = "Verifica el formato de fecha y hora."
                        }
                    }
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onCerrar
            ) {
                Text(
                    text = "Cerrar",
                    color = Lavanda
                )
            }
        }
    )
}
