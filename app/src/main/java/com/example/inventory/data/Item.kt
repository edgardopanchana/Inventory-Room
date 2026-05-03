package com.example.inventory.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa un artículo dentro de la base de datos del inventario.
 *
 * Esta clase de datos define la estructura de la tabla "items" utilizando la
 * biblioteca Room. Cada instancia de esta clase corresponde a una fila en la
 * tabla de la base de datos local de la aplicación.
 *
 * @property id El identificador único del artículo. Actúa como clave primaria (Primary Key)
 *              y la base de datos lo genera e incrementa automáticamente. Su valor por defecto es 0.
 * @property name El nombre descriptivo del artículo.
 * @property price El precio unitario del artículo.
 * @property quantity La cantidad de unidades disponibles del artículo en el inventario.
 */
@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val quantity: Int
)
