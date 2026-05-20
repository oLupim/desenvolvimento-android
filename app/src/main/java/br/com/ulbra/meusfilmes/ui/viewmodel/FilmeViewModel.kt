package br.com.ulbra.meusfilmes.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import br.com.ulbra.meusfilmes.data.database.AppDatabase
import br.com.ulbra.meusfilmes.data.repository.FilmeRepository
import br.com.ulbra.meusfilmes.model.Filme
import kotlinx.coroutines.launch

class FilmeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FilmeRepository

    val todosFilmes: LiveData<List<Filme>>

    init {
        val filmeDao = AppDatabase.getDatabase(application).filmeDao()
        repository = FilmeRepository(filmeDao)
        todosFilmes = repository.todosFilmes
    }

    fun inserirFilme(filme: Filme) {
        viewModelScope.launch {
            repository.inserirFilme(filme)
        }
    }

    fun excluirFilme(filme: Filme) {
        viewModelScope.launch {
            repository.excluirFilme(filme)
        }
    }

    fun excluirTodos() {
        viewModelScope.launch {
            repository.excluirTodos()
        }
    }
}