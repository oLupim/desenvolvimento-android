package br.com.ulbra.meusfilmes.data.repository

import androidx.lifecycle.LiveData
import br.com.ulbra.meusfilmes.data.dao.FilmeDao
import br.com.ulbra.meusfilmes.model.Filme

class FilmeRepository(private val filmeDao: FilmeDao) {

    val todosFilmes: LiveData<List<Filme>> = filmeDao.listarFilmes()

    suspend fun inserirFilme(filme: Filme) {
        filmeDao.inserirFilme(filme)
    }

    suspend fun excluirFilme(filme: Filme) {
        filmeDao.excluirFilme(filme)
    }

    suspend fun excluirTodos() {
        filmeDao.excluirTodos()
    }
}