/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.inventory.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Clase principal de la base de datos de la aplicación que utiliza la biblioteca Room.
 *
 * Actúa como el punto de acceso principal a la conexión persistente con los
 * datos SQLite subyacentes. Esta clase debe ser abstracta y extender de [RoomDatabase].
 *
 * Anotación @Database:
 * - `entities`: Un arreglo con las clases de datos (tablas) que pertenecen a esta base de datos (en este caso, [Item]).
 * - `version`: El número de versión actual del esquema de la base de datos.
 * - `exportSchema`: Establecido en `false` para no mantener un historial de exportación del esquema en las carpetas del proyecto.
 */
@Database(entities = [Item::class], version = 1, exportSchema = false)
abstract class InventoryDatabase : RoomDatabase() {

    /**
     * Proporciona el Objeto de Acceso a Datos (DAO) para interactuar con la tabla de artículos.
     *
     * La biblioteca Room se encargará de generar automáticamente el código
     * de la implementación de esta función en tiempo de compilación.
     */
    abstract fun itemDao(): ItemDao

    /**
     * Companion object que proporciona un acceso global a la base de datos,
     * implementando el patrón Singleton para evitar múltiples instancias y fugas de memoria.
     */
    companion object {

        /**
         * Almacena la única instancia de la base de datos.
         *
         * La anotación `@Volatile` asegura que el valor de esta variable esté
         * siempre actualizado y sea visible inmediatamente para todos los hilos de ejecución
         * (Threads). Esto evita que dos hilos diferentes vean valores distintos de la variable.
         */
        @Volatile
        private var Instance: InventoryDatabase? = null

        /**
         * Obtiene la instancia de la base de datos, creándola si aún no existe.
         *
         * @param context El contexto de la aplicación, necesario para que Room inicialice la base de datos.
         * @return La instancia única de [InventoryDatabase].
         */
        fun getDatabase(context: Context): InventoryDatabase {
            // Si Instance no es nulo, se retorna inmediatamente.
            // Si es nulo, se entra en un bloque sincronizado (synchronized).
            return Instance ?: synchronized(this) {
                // El bloque sincronizado asegura que solo un hilo de ejecución pueda entrar
                // a esta sección de código a la vez, garantizando que la base de datos
                // se cree una sola vez de forma segura (Thread-safe).
                Room.databaseBuilder(context, InventoryDatabase::class.java, "item_database")
                    /**
                     * Estrategia de migración: Si se cambia la versión del esquema de la base de datos
                     * y no se proporciona un camino de migración válido, Room destruirá las tablas
                     * existentes y las volverá a crear vacías, perdiendo los datos anteriores de
                     * forma permanente.
                     */
                    .fallbackToDestructiveMigration()
                    .build()
                    // Se asigna la base de datos recién construida a nuestra variable Instance
                    .also { Instance = it }
            }
        }
    }
}
