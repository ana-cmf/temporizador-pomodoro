package com.example.pomodoro

import android.widget.TextView

class Pomodoro {
    constructor(viewTempo: TextView, viewRodada: TextView, viewModo: TextView){
        this.viewTempo = viewTempo
        this.viewModo = viewModo
        this.viewRodada = viewRodada
    }

    var cronometro: Cronometro? = null
    var rodada: Int = 0
    var modo: ModoCronometro = ModoCronometro.PARADO
    var viewTempo: TextView
    var viewModo: TextView
    var viewRodada: TextView

    fun iniciar(){
        mudarRodada()
        cronometro?.start()

    }

    fun encerrar(){
        cronometro?.cancel()
        rodada = 0
        modo = ModoCronometro.PARADO
        viewTempo.text = "00:00"
    }

    fun mudarRodada(){
        if(modo == ModoCronometro.FOCO){
            if(rodada % 5 == 0){
                modo = ModoCronometro.DESCANSO_EXTENDIDO
                //1800000L = 30 minutos
                cronometro = Cronometro(1800000L, 1000L, viewTempo, this)

            } else {
                modo = ModoCronometro.DESCANSO
                //300000L = 5 minutos
                cronometro = Cronometro(300000, 1000L, viewTempo, this)
            }
        } else {
            modo = ModoCronometro.FOCO
            rodada += 1
            //1500000L = 25 minutos
            cronometro = Cronometro(1500000, 1000L, viewTempo, this)
        }

        if(modo == ModoCronometro.PARADO){
            viewRodada.text = ""
        } else {
            viewRodada.text = "Rodada $rodada"
        }

        if(modo == ModoCronometro.FOCO){
            viewModo.text = "Tempo de foco:"
        } else if(modo == ModoCronometro.PARADO){
            viewModo.text = "Inicie a contagem:"
        } else {
            viewModo.text = "Tempo de descanso:"
        }
    }
}