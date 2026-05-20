package br.com.ulbra.meusfilmes.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import br.com.ulbra.meusfilmes.model.Filme

@Dao
interface FilmeDao {

    @Query("SELECT * FROM filmes ORDER BY id DESC")
    fun listarFilmes(): LiveData<List<Filme>>

    @Insert
    suspend fun inserirFilme(filme: Filme)

    @Delete
    suspend fun excluirFilme(filme: Filme)

    @Query("DELETE FROM filmes")
    suspend fun excluirTodos()
}