package com.example.imc_app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    private lateinit var titleDensidadeCorporal: TextView
    private lateinit var textViewHeaderDensidadeCorporal: TextView
    private lateinit var textViewResultadoDensidadeCorporal: TextView
    private lateinit var textViewPeso: TextView
    private lateinit var textViewAltura: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado2)

        titleDensidadeCorporal = findViewById(R.id.titleDensidadeCorporal)
        textViewHeaderDensidadeCorporal = findViewById(R.id.textViewHeaderDensidadeCorporal)
        textViewResultadoDensidadeCorporal = findViewById(R.id.textViewResultadoDensidadeCorporal)
        textViewPeso = findViewById(R.id.textViewPeso)
        textViewAltura = findViewById(R.id.textViewAltura)
        val imc = intent.getParcelableExtra<IMC>("value")
        titleDensidadeCorporal.text = imc?.nome.toString()
        textViewHeaderDensidadeCorporal.text = imc?.calcular()

        val imcDuasCasas = String.format("%.2f", imc?.imc)
        textViewResultadoDensidadeCorporal.text = "Seu IMC $imcDuasCasas"
        textViewPeso.text = "Seu Peso ${imc?.peso}"
        textViewAltura.text = "Sua Altura ${imc?.altura}"

        // Botão voltar
        findViewById<android.widget.Button>(R.id.btnFecharResultados).setOnClickListener {
            finish()
        }
    }
}