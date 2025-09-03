package com.example.chapeuseletor

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.textResultado)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Pegar as referências das Views
        val textResultado = findViewById<TextView>(R.id.textResultado)
        val imageBrasao = findViewById<ImageView>(R.id.imageBrasao)

        // 2. Receber o nome da casa vindo da MainActivity
        val nomeCasa = intent.getStringExtra("EXTRA_CASA_NOME")

        // 3. Exibir o texto com o nome da casa
        textResultado.text = "Você pertence à... $nomeCasa!"

        // 4. Definir a imagem do brasão com base no nome da casa
        val idImagem = when (nomeCasa) {
            "Grifinória" -> R.drawable.brasao_grifinoria
            "Corvinal" -> R.drawable.brasao_corvinal
            "Sonserina" -> R.drawable.brasao_sonserina
            "Lufa-Lufa" -> R.drawable.brasao_lufa_lufa
            else -> 0
        }

        // 5. Se o ID da imagem for válido, exibi-la
        if (idImagem != 0) {
            imageBrasao.setImageResource(idImagem)
        }
    }
}
