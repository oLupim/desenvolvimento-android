package br.com.ulbra.meusfilmes.ui.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import br.com.ulbra.meusfilmes.R
import br.com.ulbra.meusfilmes.model.Filme
import br.com.ulbra.meusfilmes.ui.viewmodel.FilmeViewModel

class CadastroFilmeActivity : AppCompatActivity() {

    private val filmeViewModel: FilmeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cadastro_filme)

        val editTitulo = findViewById<EditText>(R.id.editTitulo)
        val editDiretor = findViewById<EditText>(R.id.editDiretor)
        val editAno = findViewById<EditText>(R.id.editAno)
        val editSinopse = findViewById<EditText>(R.id.editSinopse)
        val buttonSalvar = findViewById<Button>(R.id.buttonSalvar)

        buttonSalvar.setOnClickListener {
            val titulo = editTitulo.text.toString()
            val diretor = editDiretor.text.toString()
            val anoTexto = editAno.text.toString()
            val sinopse = editSinopse.text.toString()

            if (titulo.isBlank()) {
                editTitulo.error = "Informe o título do filme"
                return@setOnClickListener
            }

            if (diretor.isBlank()) {
                editDiretor.error = "Informe o diretor"
                return@setOnClickListener
            }

            if (anoTexto.isBlank()) {
                editAno.error = "Informe o ano de lançamento"
                return@setOnClickListener
            }

            val anoLancamento = anoTexto.toIntOrNull()

            if (anoLancamento == null) {
                editAno.error = "Informe um ano válido"
                return@setOnClickListener
            }

            if (sinopse.isBlank()) {
                editSinopse.error = "Informe a sinopse"
                return@setOnClickListener
            }

            val filme = Filme(
                titulo = titulo,
                diretor = diretor,
                anoLancamento = anoLancamento,
                sinopse = sinopse
            )

            filmeViewModel.inserirFilme(filme)

            Toast.makeText(this, "Filme cadastrado com sucesso", Toast.LENGTH_SHORT).show()

            finish()
        }
    }
}