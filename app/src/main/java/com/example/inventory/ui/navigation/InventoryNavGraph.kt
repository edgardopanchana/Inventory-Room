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

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.inventory.ui.home.HomeDestination
import com.example.inventory.ui.home.HomeScreen
import com.example.inventory.ui.item.ItemDetailsDestination
import com.example.inventory.ui.item.ItemDetailsScreen
import com.example.inventory.ui.item.ItemEntryDestination
import com.example.inventory.ui.item.ItemEntryScreen


/**
 * Define y proporciona el grafo de navegación principal (NavGraph) para la aplicación.
 *
 * Este Composable es el núcleo del sistema de navegación en Jetpack Compose. Utiliza un
 * [NavHost] para vincular el controlador de navegación ([navController]) con las
 * diferentes rutas (destinos) de la aplicación, orquestando qué pantalla se debe mostrar
 * en función de la ruta actual.
 *
 * @param navController El controlador central que gestiona la pila de retroceso (back stack),
 *                      el historial y el estado de la navegación.
 * @param modifier Modificador opcional para ajustar el diseño y comportamiento del contenedor
 *                 del [NavHost].
 */
@Composable
fun InventoryNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route, // Establece la pantalla Home como el punto de inicio
        modifier = modifier
    ) {
        // Ruta 1: Pantalla Principal (Home)
        composable(route = HomeDestination.route) {
            HomeScreen(
                // Navegación hacia la pantalla de creación de un nuevo artículo
                navigateToItemEntry = { navController.navigate(ItemEntryDestination.route) },
                // Navegación hacia la pantalla de detalles, inyectando el ID del artículo seleccionado
                // en la cadena de la ruta para que la siguiente pantalla pueda recuperarlo.
                navigateToItemUpdate = {
                    navController.navigate("${ItemDetailsDestination.route}/${it}")
                }
            )
        }

        // Ruta 2: Pantalla de Entrada/Creación de Artículo
        composable(route = ItemEntryDestination.route) {
            ItemEntryScreen(
                // Extrae la pantalla actual de la pila, volviendo efectivamente a la anterior
                navigateBack = { navController.popBackStack() },
                // Navega de forma jerárquica hacia arriba
                onNavigateUp = { navController.navigateUp() }
            )
        }

        // Ruta 3: Pantalla de Detalles de Artículo (Ruta con argumentos dinámicos)
        composable(
            route = ItemDetailsDestination.routeWithArgs,
            // Definición explícita del argumento esperado para evitar errores de tipo en tiempo de ejecución.
            // Se le indica a Compose Navigation que intercepte un entero (IntType).
            arguments = listOf(navArgument(ItemDetailsDestination.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            ItemDetailsScreen(
                navigateBack = { navController.navigateUp() }
            )
        }
    }
}