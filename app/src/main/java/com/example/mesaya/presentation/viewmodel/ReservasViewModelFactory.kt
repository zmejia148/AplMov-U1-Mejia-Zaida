package com.example.mesaya.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mesaya.domain.repository.ReservasRepository

class ReservasViewModelFactory(
    private val repositorio: ReservasRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                ReservasViewModel::class.java
            )
        ) {
            return ReservasViewModel(repositorio) as T
        }

        throw IllegalArgumentException(
            "Clase ViewModel desconocida."
        )
    }
}