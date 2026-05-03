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

import kotlinx.coroutines.flow.Flow

/**
 * Implementación concreta de [ItemsRepository] que gestiona los datos de forma local (offline).
 *
 * Esta clase representa la única fuente de la verdad (Single Source of Truth) para los datos
 * de los artículos dentro de la aplicación. Cumple con el contrato establecido por
 * [ItemsRepository], delegando la ejecución real de las operaciones de lectura y escritura
 * al [ItemDao] proporcionado.
 *
 * Al separar esta implementación de la interfaz, mantenemos una arquitectura limpia (Clean Architecture),
 * permitiendo en el futuro cambiar la fuente de datos o facilitar la inyección de dependencias
 * para realizar pruebas unitarias sin afectar al resto del sistema.
 *
 * @property itemDao El Objeto de Acceso a Datos que contiene las consultas de Room.
 *                   Se inyecta a través del constructor.
 */
class OfflineItemsRepository(private val itemDao: ItemDao) : ItemsRepository {

    /**
     * Recupera el flujo de todos los artículos delegando la llamada a [ItemDao.getAllItems].
     */
    override fun getAllItemsStream(): Flow<List<Item>> = itemDao.getAllItems()

    /**
     * Recupera el flujo de un artículo específico delegando la llamada a [ItemDao.getItem].
     */
    override fun getItemStream(id: Int): Flow<Item?> = itemDao.getItem(id)

    /**
     * Inserta un artículo delegando la operación suspendida a [ItemDao.insert].
     */
    override suspend fun insertItem(item: Item) = itemDao.insert(item)
}
