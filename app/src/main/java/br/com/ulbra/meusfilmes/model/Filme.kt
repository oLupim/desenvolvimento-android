package br.com.ulbra.meusfilmes.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "filmes")
data class Filme(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val diretor: String,
    val anoLancamento: Int,
    val sinopse: String
)