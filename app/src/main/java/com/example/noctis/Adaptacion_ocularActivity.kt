package com.example.noctis

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Adaptacion_ocularActivity : AppCompatActivity() {

    private var tiempoRestante: Long = 20 * 60 * 1000
    private var cuentaAtras: CountDownTimer? = null
    private var temporizadorActivo = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("NOCTIS", "onCreate ejecutado")

        enableEdgeToEdge()
        setContentView(R.layout.activity_adaptacion_ocular)

        if (savedInstanceState != null) {
            tiempoRestante = savedInstanceState.getLong("tiempoRestante")
            temporizadorActivo = savedInstanceState.getBoolean("temporizadorActivo")
        }

        val contador = findViewById<TextView>(R.id.contador)

        val minutos = tiempoRestante / 60000
        val segundos = (tiempoRestante % 60000) / 1000

        contador.text = String.format("%02d:%02d", minutos, segundos)

        val btnIniciar = findViewById<Button>(R.id.btnIniciar)

        btnIniciar.setOnClickListener {
            iniciarTemporizador(contador)
        }

        val btnPausar = findViewById<Button>(R.id.btnPausar)

        btnPausar.setOnClickListener {
            cuentaAtras?.cancel()
            temporizadorActivo = false
        }
        val btnReiniciar = findViewById<Button>(R.id.btnReiniciar)

        btnReiniciar.setOnClickListener {
            reiniciarTemporizador(contador)
        }
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.adaptacion)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (temporizadorActivo) {
            iniciarTemporizador(contador)
        }

    }

    private fun iniciarTemporizador(contador: TextView) {
        cuentaAtras?.cancel()

        temporizadorActivo = true

        cuentaAtras = object : CountDownTimer(tiempoRestante, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                tiempoRestante = millisUntilFinished

                val minutos = tiempoRestante / 60000
                val segundos = (tiempoRestante % 60000) / 1000

                contador.text = String.format("%02d:%02d", minutos, segundos)
            }

            override fun onFinish() {
                contador.text = "00:00"
                tiempoRestante = 0
                temporizadorActivo = false
            }
        }.start()
    }

    private fun reiniciarTemporizador(contador: TextView) {
        cuentaAtras?.cancel()
        tiempoRestante = 20 * 60 * 1000
        temporizadorActivo = false
        contador.text = "20:00"
    }

    override fun onStart() {
        super.onStart()
        Log.d("NOCTIS", "onStart ejecutado")
    }

    override fun onResume() {
        super.onResume()
        Log.d("NOCTIS", "onResume ejecutado")
    }

    override fun onPause() {
        super.onPause()
        Log.d("NOCTIS", "onPause ejecutado")
    }

    override fun onStop() {
        super.onStop()
        Log.d("NOCTIS", "onStop ejecutado")
    }

    override fun onDestroy() {
        super.onDestroy()
        cuentaAtras?.cancel()
        Log.d("NOCTIS", "onDestroy ejecutado")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        outState.putLong("tiempoRestante", tiempoRestante)
        outState.putBoolean("temporizadorActivo", temporizadorActivo)
    }
}