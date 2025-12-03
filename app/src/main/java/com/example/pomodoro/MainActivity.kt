package com.example.pomodoro

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pomodoro.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var pomodoro: Pomodoro

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.txtTitulo.text = "Temporizador Pomodoro"

        pomodoro = Pomodoro(binding.txtCronometro, binding.txtRodada, binding.txtModo)

        binding.btnIniciar.setOnClickListener {
            if(pomodoro.modo == ModoCronometro.PARADO){
                pomodoro.iniciar()
                binding.txtRodada.text = "Rodada "+pomodoro.rodada
            }

        }

        binding.btnCancelar.setOnClickListener {
            pomodoro.encerrar()
            binding.txtModo.text = "Inicie a contagem:"
            binding.txtRodada.text = ""
        }

    }

    override fun onResume() {
        super.onResume()

    }

    override fun onDestroy() {
        super.onDestroy()
        pomodoro.encerrar()

    }
}