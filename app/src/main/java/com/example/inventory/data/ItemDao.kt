package com.example.inventory.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Objeto de Acceso a Datos (DAO) para la entidad [Item].
 *
 * Proporciona los métodos abstractos que Room utilizará para generar las 
 * implementaciones de las consultas a la base de datos. Define cómo la aplicación
 * interactúa con la tabla "items".
 */
@Dao
interface ItemDao {

    /**
     * Recupera todos los artículos de la base de datos, ordenados alfabéticamente 
     * de forma ascendente por su nombre.
     * El tipo de retorno es un [Flow]. Esto hace que la consulta sea reactiva: Room
     * ejecutará la consulta en un hilo en segundo plano y emitirá automáticamente
     * una nueva lista cada vez que los datos de la tabla "items" cambien. Esto es
     * ideal para recolectar el estado directamente desde Jetpack Compose.
     * @return Un [Flow] que emite la lista actualizada de artículos.
     */
    @Query("SELECT * from items ORDER BY name ASC")
    fun getAllItems(): Flow<List<Item>>

    /**
     * Recupera un artículo específico de la base de datos a través de su identificador.
     * Al igual que [getAllItems], retorna un [Flow] para observar cualquier cambio 
     * en tiempo real que ocurra en este registro específico.
     * @param id El identificador único del artículo que se desea buscar.
     * @return Un [Flow] que emite el artículo correspondiente al [id] proporcionado.
     */
    @Query("SELECT * from items WHERE id = :id")
    fun getItem(id: Int): Flow<Item>

    /**
     * Inserta un nuevo artículo en la base de datos.
     * Al estar marcada con `suspend`, esta operación de escritura se debe ejecutar 
     * dentro de una Corrutina, asegurando que no se bloquee el hilo principal (Main Thread).
     * @param item El artículo que se va a insertar en la base de datos.
     * @see OnConflictStrategy.IGNORE Se especifica que, en caso de conflicto (por ejemplo, 
     * si se intenta insertar un artículo con un [Item.id] que ya existe), Room ignorará 
     * la nueva inserción y mantendrá el registro original intacto.
     */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: Item)
}