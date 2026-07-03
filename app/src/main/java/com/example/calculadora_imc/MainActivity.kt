package com.example.calculadora_imc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputPeso = findViewById<EditText>(R.id.inputPeso)
        val inputAltura = findViewById<EditText>(R.id.inputAltura)
        val btnCalcular = findViewById<Button>(R.id.bntCalcular)
        val txtresultado = findViewById<TextView>(R.id.txtResultado)



        btnCalcular.setOnClickListener {

            val peso = inputPeso.text.toString().trim().toFloatOrNull()
            val altura = inputAltura.text.toString().trim().toFloatOrNull()

            if (peso == null || altura == null ) {
                Toast.makeText(this, "insira o valor decimal numerico qualificado",
                    Toast.LENGTH_SHORT).show()
        } else {
                Toast.makeText(this, "valor aceito com sucesso",
                    Toast.LENGTH_SHORT).show()

            val imc = peso / (altura * altura)
            val imcSimples =  "%.2f".format(imc)

             if (imc < 18.5) {
                 txtresultado.text = "abaixo do peso | $imcSimples"
                 txtresultado.setTextColor(Color.parseColor("#30CFF2"))
             } else if ( imc <= 24.9 ) {
                 txtresultado.text = "peso normal | $imcSimples"
                 txtresultado.setTextColor(Color.parseColor("#04D924"))
             } else if ( imc <= 29.9 ) {
                 txtresultado.text = "sobrepeso | $imcSimples"
                 txtresultado.setTextColor(Color.parseColor("#F2AE30"))
             } else if ( imc <= 39.9) {
                 txtresultado.text = "obesidade | $imcSimples"
                 txtresultado.setTextColor(Color.parseColor("#F25C05"))
             } else {
                 txtresultado.text = " obesidade extrema,| $imcSimples"
                 txtresultado.setTextColor(Color.parseColor("#FE0000"))
             }

            }











        }



    }
}