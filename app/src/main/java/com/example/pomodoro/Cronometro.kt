package com.example.pomodoro

import android.icu.util.Calendar
import android.os.CountDownTimer
import android.widget.TextView

class Cronometro : CountDownTimer {
    constructor(tempoRestante: Long, intervalo: Long, view: TextView, pomodoro: Pomodoro) :
            super(tempoRestante, intervalo) {
                this.view = view
                this.tempoRestante = tempoRestante
                this.pomodoro = pomodoro
    }

    private var tempoRestante: Long
    var pomodoro: Pomodoro
    private var view: TextView

    override fun onFinish() {
        tempoRestante = 0L
        pomodoro.iniciar()
    }

    override fun onTick(millisUntilFinished: Long) {
        tempoRestante = millisUntilFinished
        var tempoAtualizado = gerarString(Calendar.MINUTE, tempoRestante)+":"+gerarString(Calendar.SECOND, tempoRestante)
        view.text = tempoAtualizado
    }

    fun gerarString(unidadeTempo: Int, millisUntilFinished: Long): String {
        var calendario = Calendar.getInstance()
        calendario.timeInMillis = millisUntilFinished

        var tempoRestante = calendario.get(unidadeTempo)
        if (tempoRestante >= 10) {
            return "" + tempoRestante
        }
        return "0$tempoRestante"


    }
}