package br.com.ulbra.meusfilmes.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import br.com.ulbra.meusfilmes.data.dao.FilmeDao
import br.com.ulbra.meusfilmes.model.Filme

@Database(
    entities = [Filme::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun filmeDao(): FilmeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "meus_filmes_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}