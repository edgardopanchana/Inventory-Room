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

package com.example.inventory.ui

import android.app.Application
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.inventory.InventoryApplication
import com.example.inventory.ui.home.HomeViewModel
import com.example.inventory.ui.item.ItemDetailsViewModel
import com.example.inventory.ui.item.ItemEntryViewModel


/**
 * Objeto que proporciona una Fábrica (Factory) centralizada para crear las instancias
 * de todos los ViewModels utilizados en la aplicación de inventario.
 *
 * Dado que nuestros ViewModels requieren dependencias externas (como el repositorio de datos)
 * para funcionar, el sistema Android no puede instanciarlos por defecto. Esta fábrica
 * centraliza la lógica de creación, actuando como el punto donde conectamos la capa
 * de datos (a través del contenedor de inyección de dependencias) con la capa de presentación.
 */
object AppViewModelProvider {

    /**
     * Instancia de la fábrica configurada utilizando el DSL `viewModelFactory`.
     *
     * Contiene un bloque `initializer` por cada ViewModel de la aplicación. Cuando
     * un Composable solicita un ViewModel, esta fábrica busca el inicializador
     * correspondiente y ejecuta su código para construirlo y devolverlo.
     */
    val Factory = viewModelFactory {

        // Inicializador para ItemEntryViewModel (Pantalla de creación)
        initializer {
            // Accedemos al repositorio inyectándolo desde el contenedor global de la aplicación
            ItemEntryViewModel(inventoryApplication().container.itemsRepository)
        }

        // Inicializador para ItemDetailsViewModel (Pantalla de detalles)
        initializer {
            ItemDetailsViewModel(
                // createSavedStateHandle() extrae los argumentos de navegación (como el ID del ítem)
                // del estado guardado y se lo pasa al ViewModel.
                this.createSavedStateHandle(),
                inventoryApplication().container.itemsRepository
            )
        }

        // Inicializador para HomeViewModel (Pantalla principal)
        initializer {
            HomeViewModel(inventoryApplication().container.itemsRepository)
        }
    }
}

/**
 * Función de extensión para [CreationExtras] que facilita la obtención de la
 * instancia global de la aplicación ([InventoryApplication]).
 *
 * Durante la creación de un ViewModel en la fábrica, Android proporciona un objeto
 * [CreationExtras] que contiene información sobre el entorno, incluyendo una referencia
 * a la clase Application. Esta función extrae esa referencia de forma segura y la
 * convierte (castea) a nuestra clase específica, permitiéndonos acceder al `container`
 * de dependencias.
 *
 * @return La instancia de la aplicación en ejecución casteada a [InventoryApplication].
 */
fun CreationExtras.inventoryApplication(): InventoryApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as InventoryApplication)