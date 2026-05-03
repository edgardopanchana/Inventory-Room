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

package com.example.inventory.ui.navigation

/**
 * Define el contrato base para todos los destinos de navegación dentro de la aplicación.
 *
 * Al implementar esta interfaz, cada pantalla (o el objeto que la represente, como `HomeDestination`)
 * garantiza tener las propiedades esenciales necesarias para integrarse de forma estructurada
 * en el grafo de navegación (NavGraph) y para configurar elementos comunes de la interfaz
 * de usuario, como los títulos en la barra superior (TopAppBar).
 */
interface NavigationDestination {

    /**
     * Nombre único que define la ruta (path) para acceder al Composable asociado.
     *
     * Esta cadena de texto es utilizada internamente por el `NavController` de
     * Jetpack Compose Navigation para identificar, agregar a la pila de retroceso
     * (back stack) y navegar hacia el destino correcto.
     */
    val route: String

    /**
     * Identificador del recurso de cadena (String resource ID, ej. `R.string.mi_titulo`)
     * que contiene el texto del título que se mostrará en la pantalla.
     *
     * Almacenar una referencia al recurso en lugar de un `String` directo permite
     * aprovechar el sistema de recursos de Android para facilitar la internacionalización
     * y el manejo de múltiples idiomas.
     */
    val titleRes: Int
}