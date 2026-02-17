package com.example.AppPrueba1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val EditText = findViewById<EditText>(R.id.NewMesange)
        val miButton = findViewById<Button>(R.id.button2)
        val Texto = findViewById<TextView>(R.id.mensajetextView2)

        miButton.setOnClickListener {
            val nuevoTexto = EditText.text.toString()

            if(nuevoTexto.isNotEmpty()){
                Texto.text = "hola, $nuevoTexto"
            } else{
                Texto.text = "porfavor Escribe algo"
            }
        }
    }
}