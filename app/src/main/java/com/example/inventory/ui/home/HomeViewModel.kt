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

package com.example.inventory.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory.data.Item
import com.example.inventory.data.ItemsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn


/**
 * ViewModel encargado de gestionar los datos y el estado de la pantalla principal (Home).
 *
 * Este ViewModel actúa como intermediario entre la capa de datos ([ItemsRepository])
 * y la capa de interfaz de usuario (UI). Su responsabilidad principal es recuperar
 * la lista de artículos de la base de datos y exponerla como un estado reactivo
 * que la UI pueda observar y pintar.
 *
 * @param itemsRepository El repositorio inyectado que proporciona acceso a los datos de los artículos.
 */
class HomeViewModel(itemsRepository: ItemsRepository) : ViewModel() {

    /**
     * Contiene y expone el estado de la interfaz de usuario para la pantalla principal.
     *
     * Se construye transformando el flujo reactivo continuo (Flow) proveniente de la
     * base de datos en un [StateFlow], el cual es un flujo observable que está diseñado
     * específicamente para mantener y emitir un estado actual a las vistas en Compose.
     *
     * El proceso de construcción es el siguiente:
     * 1. `getAllItemsStream()`: Obtiene el flujo de la lista de [Item]s del repositorio.
     * 2. `map`: Transforma la lista de entidades de dominio en un objeto de estado [HomeUiState].
     * 3. `stateIn`: Convierte el flujo frío en un [StateFlow] caliente, vinculándolo
     *    al ciclo de vida del ViewModel (`viewModelScope`).
     *
     * Se utiliza [SharingStarted.WhileSubscribed] para optimizar recursos: la recolección
     * de datos de la base de datos se detiene si la vista deja de observar. El [TIMEOUT_MILLIS]
     * asegura que el flujo no se cancele inmediatamente ante cambios de configuración rápidos
     * (como la rotación de la pantalla del dispositivo).
     */
    val homeUiState: StateFlow<HomeUiState> =
        itemsRepository.getAllItemsStream().map { HomeUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = HomeUiState()
            )

    companion object {
        /**
         * Tiempo de espera en milisegundos (5 segundos) antes de detener la recolección
         * del flujo de datos del repositorio cuando no hay observadores activos en la UI.
         */
        private const val TIMEOUT_MILLIS = 5_000L
    }
}

/**
 * Representa el estado de la interfaz de usuario (UI State) para la pantalla `HomeScreen`.
 *
 * Agrupar el estado en una clase de datos es una práctica fundamental en las
 * arquitecturas de Flujo de Datos Unidireccional (UDF - Unidirectional Data Flow).
 * Permite enviar una única fuente de verdad estructurada hacia la vista.
 *
 * @property itemList La lista actual de artículos que se debe mostrar en la pantalla.
 *                    Su valor por defecto es una lista vacía para el estado inicial.
 */
data class HomeUiState(val itemList: List<Item> = listOf())