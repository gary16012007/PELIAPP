package com.gdcj.peliapp.data.local.entity

import androidx.room.*

@Entity(
    tableName = "peliculas",
    foreignKeys = [
        ForeignKey(
            entity = CategoriaEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoriaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("categoriaId")]
)
data class PeliculaEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,
    val duracion: String,
    val director: String,
    val categoriaId: Int
)