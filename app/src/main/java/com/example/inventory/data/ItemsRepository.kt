package com.example.inventory.data

import kotlinx.coroutines.flow.Flow

/**
 * Repositorio que proporciona las operaciones para interactuar con los datos de [Item].
 * Esta interfaz actúa como un contrato, definiendo qué operaciones se pueden
 * realizar con los artículos sin exponer cómo se implementan. Al utilizar este
 * patrón, abstraemos la fuente de datos subyacente (como Room, una API de red,
 * etc.), lo que facilita el mantenimiento, las pruebas (testing) y mantiene
 * la capa de presentación (UI) independiente de los detalles de los datos.
 */
interface ItemsRepository {

    /**
     * Recupera todos los artículos desde la fuente de datos configurada.
     * @return Un flujo ([Flow]) continuo que emite la lista de todos los [Item]s.
     *         Cualquier cambio en la fuente de datos provocará automáticamente
     *         la emisión de una lista actualizada.
     */
    fun getAllItemsStream(): Flow<List<Item>>

    /**
     * Recupera un artículo específico de la fuente de datos que coincida con el [id] proporcionado.
     * @param id El identificador único del artículo que se desea buscar.
     * @return Un [Flow] que emite el [Item] correspondiente, o `null` si no se encuentra
     *         ningún artículo con ese identificador.
     */
    fun getItemStream(id: Int): Flow<Item?>

    /**
     * Inserta un nuevo artículo en la fuente de datos.
     * Al estar marcada como `suspend`, esta operación se prepara para ser ejecutada
     * de forma segura dentro de una corrutina, delegando la carga de trabajo
     * de escritura fuera del hilo principal.
     *
     * @param item El objeto [Item] que se va a guardar.
     */
    suspend fun insertItem(item: Item)
}