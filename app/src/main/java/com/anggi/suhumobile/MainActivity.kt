package com.anggi.suhumobile

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputCelcius = findViewById<EditText>(R.id.inputCelcius)
        val btnKonversi = findViewById<Button>(R.id.btnKonversi)
        val hasilKonversi = findViewById<TextView>(R.id.hasilKonversi)

        btnKonversi.setOnClickListener {
            val inputText = inputCelcius.text.toString()

            if (inputText.isEmpty()) {
                Toast.makeText(this, "Masukkan suhu terlebih dahulu!", Toast.LENGTH_SHORT).show()
            } else {
                val celcius = inputText.toDouble()
                val fahrenheit = (celcius * 9 / 5) + 32
                hasilKonversi.text = "Hasil: %.2f °F".format(fahrenheit)
            }
        }
    }
}