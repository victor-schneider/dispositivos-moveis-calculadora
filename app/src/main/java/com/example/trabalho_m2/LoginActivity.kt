package com.example.trabalho_m2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val campoCpf = findViewById<EditText>(R.id.campoCpf)
        val campoSenha = findViewById<EditText>(R.id.campoSenha)
        val botao = findViewById<Button>(R.id.botaoLogin)

        botao.setOnClickListener {
            val cpf = campoCpf.text.toString()
            val senha = campoSenha.text.toString()

            if (cpf.length == 11 && senha == "admin") {
                val intent = Intent(this, CalculatorActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                val alert = AlertDialog.Builder(this)
                alert.setTitle("Erro")
                alert.setMessage("O CPF deve ter 11 dígitos e a senha ser 'admin'!")
                alert.setPositiveButton("OK", null)
                alert.show()
            }
        }
    }
}
