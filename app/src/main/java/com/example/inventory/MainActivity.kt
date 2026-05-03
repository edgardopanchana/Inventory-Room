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
package com.example.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.inventory.ui.theme.InventoryTheme


/**
 * Actividad principal y punto de entrada (Entry Point) de la aplicación Android.
 *
 * Al heredar de [ComponentActivity] en lugar de `AppCompatActivity`, indicamos que
 * esta aplicación utiliza Jetpack Compose para su interfaz gráfica de usuario (UI),
 * prescindiendo del sistema tradicional de vistas basadas en XML.
 */
class MainActivity : ComponentActivity() {

    /**
     * Método del ciclo de vida que se llama cuando se crea la actividad.
     * Aquí se configura la UI inicial y el entorno gráfico de la aplicación.
     *
     * @param savedInstanceState Si la actividad se está reiniciando después de haber sido
     *                           destruida (ej. rotación de pantalla), este Bundle contiene
     *                           los datos más recientes suministrados.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        // Habilita el diseño de borde a borde (Edge-to-Edge).
        // Esto permite que el contenido de la aplicación se dibuje por debajo de las
        // barras del sistema (como la barra de estado superior y la barra de navegación inferior),
        // ofreciendo una experiencia visual más inmersiva y moderna.
        enableEdgeToEdge()

        super.onCreate(savedInstanceState)

        // Define el contenido composable de la actividad.
        // Actúa como el puente entre el mundo del ciclo de vida tradicional de Android
        // y el entorno reactivo de Jetpack Compose.
        setContent {
            // Aplica el tema de diseño general (colores, tipografía, formas) a toda la jerarquía.
            InventoryTheme {
                // Surface es un contenedor de Material Design que establece el color de
                // fondo predeterminado y maneja la elevación. Se expande para ocupar
                // todo el tamaño disponible en la pantalla.
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    // Invoca el componente raíz que contiene el grafo de navegación de la aplicación.
                    InventoryApp()
                }
            }
        }
    }
}