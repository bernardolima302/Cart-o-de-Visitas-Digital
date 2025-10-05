package com.example.cartodevisitasdigital

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textViewNome = findViewById<TextView>(R.id.textViewNome)
        val buttonVerDetalhes = findViewById<Button>(R.id.buttonVerDetalhes)


        val nome = "Bernardo Lima de Jesus"
        val profissao = "Desenvolvedor Android"

        textViewNome.text = nome
        findViewById<TextView>(R.id.textViewProfissao).text = profissao


        buttonVerDetalhes.setOnClickListener {
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("NOME", nome)
            startActivity(intent)
        }
    }
}
