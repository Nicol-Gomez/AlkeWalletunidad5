package com.example.alkewallet

import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var tvSaldo: TextView
    private lateinit var tvMensaje: TextView
    private lateinit var etMonto: EditText
    private lateinit var btnDepositar: Button
    private lateinit var btnRetirar: Button

    private var saldo = 10000.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSaldo = findViewById(R.id.tvSaldo)
        tvMensaje = findViewById(R.id.tvMensaje)
        etMonto = findViewById(R.id.etMonto)
        btnDepositar = findViewById(R.id.btnDepositar)
        btnRetirar = findViewById(R.id.btnRetirar)

        actualizarSaldo()

        btnDepositar.setOnClickListener {
            val montoTexto = etMonto.text.toString().trim()

            if (TextUtils.isEmpty(montoTexto)) {
                Toast.makeText(this, "Ingresa un monto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val monto = montoTexto.toDouble()

            if (monto <= 0) {
                tvMensaje.text = "El monto debe ser mayor que 0"
                return@setOnClickListener
            }

            saldo += monto
            actualizarSaldo()
            tvMensaje.text = "Depósito realizado con éxito"
            etMonto.setText("")
        }

        btnRetirar.setOnClickListener {
            val montoTexto = etMonto.text.toString().trim()

            if (TextUtils.isEmpty(montoTexto)) {
                Toast.makeText(this, "Ingresa un monto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val monto = montoTexto.toDouble()

            if (monto <= 0) {
                tvMensaje.text = "El monto debe ser mayor que 0"
                return@setOnClickListener
            }

            if (monto > saldo) {
                tvMensaje.text = "Saldo insuficiente"
                return@setOnClickListener
            }

            saldo -= monto
            actualizarSaldo()
            tvMensaje.text = "Retiro realizado con éxito"
            etMonto.setText("")
        }
    }

    private fun actualizarSaldo() {
        tvSaldo.text = String.format(Locale.getDefault(), "$%.0f", saldo)
    }
}