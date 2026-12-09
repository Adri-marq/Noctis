package com.example.noctis

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnMiNoche = findViewById<Button>(R.id.btnMiNoche)
        val btnAdaptacion = findViewById<Button>(R.id.btnAdaptacion)
        val btnAcercaDe = findViewById<Button>(R.id.btnAcercaDe)

        btnMiNoche.setOnClickListener {
            startActivity(Intent(this, MinocheActivity::class.java))
        }

        btnAdaptacion.setOnClickListener {
            startActivity(Intent(this, Adaptacion_ocularActivity::class.java))
        }

        btnAcercaDe.setOnClickListener {
            val url = "https://github.com/Adri-marq/Noctis"
            val intent = Intent(Intent.ACTION_VIEW, url.toUri())
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }
}