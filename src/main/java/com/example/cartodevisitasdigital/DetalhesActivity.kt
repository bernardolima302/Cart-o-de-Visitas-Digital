package com.example.cartodevisitasdigital

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        // Recuperando o nome enviado pela MainActivity
        val nome = intent.getStringExtra("NOME") ?: "Desconhecido"
        val textViewSaudacao = findViewById<TextView>(R.id.textViewSaudacao)
        textViewSaudacao.text = "Sobre $nome"

        // Interação com o telefone
        val textViewTelefone = findViewById<TextView>(R.id.textViewTelefone)
        textViewTelefone.setOnClickListener {
            val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+5511987654321"))
            startActivity(dialIntent)
        }

        // Interação com o e-mail
        val textViewEmail = findViewById<TextView>(R.id.textViewEmail)
        textViewEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:exemplo@dominio.com"))
            startActivity(emailIntent)
        }

        // Interação com o site/LinkedIn
        val textViewSite = findViewById<TextView>(R.id.textViewSite)
        textViewSite.setOnClickListener {
            val siteIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://linkedin.com/in/exemplo"))
            startActivity(siteIntent)
        }

        // Compartilhar contato
        val buttonCompartilhar = findViewById<Button>(R.id.buttonCompartilhar)
        buttonCompartilhar.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Nome: $nome\nTelefone: +55 11 98765-4321\nE-mail: exemplo@dominio.com")
            startActivity(Intent.createChooser(shareIntent, "Compartilhar contato via"))
        }
    }
}
