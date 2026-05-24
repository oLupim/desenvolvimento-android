package br.com.ulbra.meusfilmes.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.meusfilmes.R
import br.com.ulbra.meusfilmes.ui.adapters.FilmeAdapter
import br.com.ulbra.meusfilmes.ui.viewmodel.FilmeViewModel
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog


class MainActivity : AppCompatActivity() {

    private val filmeViewModel: FilmeViewModel by viewModels()

    private lateinit var filmeAdapter: FilmeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        setupRecyclerView()
        setupClicks()
        initViewModel()
    }

    private fun setupRecyclerView() {
        val recyclerFilmes = findViewById<RecyclerView>(R.id.recyclerFilmes)

        filmeAdapter = FilmeAdapter { filme ->
            filmeViewModel.excluirFilme(filme)
        }

        recyclerFilmes.layoutManager = LinearLayoutManager(this)
        recyclerFilmes.adapter = filmeAdapter
    }

    private fun setupClicks() {
        val buttonAdicionar = findViewById<Button>(R.id.buttonAdicionar)
        val buttonExcluirTodos = findViewById<Button>(R.id.buttonExcluirTodos)

        buttonAdicionar.setOnClickListener {
            val intent = Intent(this, CadastroFilmeActivity::class.java)
            startActivity(intent)
        }

        buttonExcluirTodos.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Limpar coleção")
                .setMessage("Deseja remover todos os filmes cadastrados?")
                .setPositiveButton("Sim") { _, _ ->
                    filmeViewModel.excluirTodos()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }

    private fun initViewModel() {
        val textListaVazia = findViewById<TextView>(R.id.textListaVazia)
        val recyclerFilmes = findViewById<RecyclerView>(R.id.recyclerFilmes)

        filmeViewModel.todosFilmes.observe(this) { filmes ->
            filmeAdapter.submitList(filmes)

            if (filmes.isEmpty()) {
                textListaVazia.visibility = View.VISIBLE
                recyclerFilmes.visibility = View.GONE
            } else {
                textListaVazia.visibility = View.GONE
                recyclerFilmes.visibility = View.VISIBLE
            }
        }
    }
}