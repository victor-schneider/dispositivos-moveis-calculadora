package com.example.trabalho_m2

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {

    private lateinit var n1: EditText
    private lateinit var n2: EditText
    private lateinit var res: TextView
    private lateinit var share: Button
    
    private var resultadoTotal: Double = 0.0
    private var resultText: String = ""
    private var sinal: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        n1 = findViewById(R.id.num1)
        n2 = findViewById(R.id.num2)
        res = findViewById(R.id.resultado)
        share = findViewById(R.id.btnShare)

        val bSoma = findViewById<Button>(R.id.btnSoma)
        val bSub = findViewById<Button>(R.id.btnSub)
        val bMulti = findViewById<Button>(R.id.btnMult)
        val bDiv = findViewById<Button>(R.id.btnDiv)

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val taCheio = n1.text.isNotEmpty() && n2.text.isNotEmpty()
                bSoma.isEnabled = taCheio
                bSub.isEnabled = taCheio
                bMulti.isEnabled = taCheio
                bDiv.isEnabled = taCheio
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        n1.addTextChangedListener(watcher)
        n2.addTextChangedListener(watcher)

        bSoma.setOnClickListener { calcular("+") }
        bSub.setOnClickListener { calcular("-") }
        bMulti.setOnClickListener { calcular("*") }
        bDiv.setOnClickListener { calcular("/") }

        share.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            val texto = "${n1.text} $sinal ${n2.text} = $resultText"
            intent.putExtra(Intent.EXTRA_TEXT, texto)
            startActivity(Intent.createChooser(intent, "Enviar"))
        }
    }

    private fun calcular(op: String) {
        val num1 = n1.text.toString().toDouble()
        val num2 = n2.text.toString().toDouble()

        if (op == "+") resultadoTotal = num1 + num2
        if (op == "-") resultadoTotal = num1 - num2
        if (op == "*") resultadoTotal = num1 * num2
        if (op == "/") resultadoTotal = num1 / num2

        resultText = if (resultadoTotal % 1.0 == 0.0) {
            resultadoTotal.toLong().toString()
        } else {
            resultadoTotal.toString()
        }

        sinal = op
        res.text = getString(R.string.result_label, resultText)
        share.visibility = View.VISIBLE
    }
}
