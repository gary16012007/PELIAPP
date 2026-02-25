package com.gdcj.peliapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.gdcj.peliapp.data.local.dao.CategoriaDao
import com.gdcj.peliapp.data.local.dao.PeliculaDao
import com.gdcj.peliapp.data.local.entity.CategoriaEntity
import com.gdcj.peliapp.data.local.entity.PeliculaEntity

@Database(
    entities = [PeliculaEntity::class, CategoriaEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun peliculaDao(): PeliculaDao
    abstract fun categoriaDao(): CategoriaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "peliapp_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}