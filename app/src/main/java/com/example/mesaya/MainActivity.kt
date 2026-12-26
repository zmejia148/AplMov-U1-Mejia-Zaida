
package com.example.mesaya

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.mesaya.data.repository.ReservasRepositoryImpl
import com.example.mesaya.presentation.screen.ReservasScreen
import com.example.mesaya.presentation.viewmodel.ReservasViewModel
import com.example.mesaya.presentation.viewmodel.ReservasViewModelFactory
import com.example.mesaya.ui.theme.MesaYaTheme

class MainActivity : ComponentActivity() {

    private val reservasViewModel: ReservasViewModel by lazy {

        val repositorio = ReservasRepositoryImpl()

        val factory = ReservasViewModelFactory(
            repositorio
        )

        ViewModelProvider(
            this,
            factory
        )[ReservasViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(
            "MesaYaLifecycle",
            "onCreate: actividad creada"
        )

        enableEdgeToEdge()

        setContent {
            MesaYaTheme {
                ReservasScreen(
                    viewModel = reservasViewModel
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()

        Log.d(
            "MesaYaLifecycle",
            "onResume: actividad visible e interactiva"
        )
    }

    override fun onPause() {
        super.onPause()

        Log.d(
            "MesaYaLifecycle",
            "onPause: actividad pierde el foco"
        )
    }
}
