package com.example.inventory.data

import android.content.Context


/**
 * Contenedor principal de la aplicación utilizado para la Inyección de Dependencias manual.
 *
 * Esta interfaz define las dependencias principales que estarán disponibles globalmente
 * para el resto de la aplicación (como los ViewModels). Al utilizar un contenedor
 * centralizado (patrón Service Locator o App Container), evitamos instanciar las
 * clases directamente en los lugares donde se necesitan, promoviendo un código con
 * bajo acoplamiento, más modular y fácil de someter a pruebas (testing).
 */
interface AppContainer {
    val itemsRepository: ItemsRepository
}

/**
 * Implementación concreta de [AppContainer] que proporciona las instancias reales
 * de las dependencias requeridas por la aplicación de inventario.
 *
 * @property context El contexto general de la aplicación, necesario para inicializar
 *                   componentes a nivel del sistema, como la construcción de la base de
 *                   datos local con Room.
 */
class AppDataContainer(private val context: Context) : AppContainer {

    /**
     * Proporciona la implementación concreta de [ItemsRepository], configurada
     * para trabajar con datos locales (offline).
     *
     * Se utiliza el delegado `by lazy` para lograr una inicialización diferida (perezosa).
     * Esto significa que el objeto [OfflineItemsRepository] (y por ende, la conexión a la
     * [InventoryDatabase]) no se construirá en la memoria hasta que la propiedad
     * `itemsRepository` sea requerida por primera vez. Todas las llamadas subsiguientes
     * devolverán la misma instancia creada inicialmente, optimizando así los recursos.
     */
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(InventoryDatabase.getDatabase(context).itemDao())
    }
}