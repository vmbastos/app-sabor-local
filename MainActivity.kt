package com.saborlocal.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialização do botão de finalizar venda
        val btnFinalizarVenda = findViewById<Button>(R.id.btnFinalizarVenda)
        
        // Simulação da lógica de integração com Firebase para baixar estoque
        btnFinalizarVenda.setOnClickListener {
            registrarVendaNuvem()
            Toast.makeText(this, "Venda registrada e estoque atualizado com sucesso!", Toast.LENGTH_LONG).show()
        }
    }
  private fun registrarVendaNuvem() {
        // Todo: Implementar chamada à API do Firebase Realtime Database
        // Esta função garantirá que o estoque não fique negativo.
    }
}
