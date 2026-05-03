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

import android.app.Application
import com.example.inventory.data.AppContainer
import com.example.inventory.data.AppDataContainer

/**
 * Clase base de la aplicación que se instancia antes que cualquier otro componente
 * (como Actividades, Fragmentos o Servicios).
 *
 * Heredar de [Application] nos otorga un ciclo de vida global, lo que lo convierte en
 * el lugar ideal para inicializar componentes que deben persistir en memoria mientras
 * la aplicación esté viva. En esta arquitectura, su propósito principal es inicializar
 * el contenedor de Inyección de Dependencias manual ([AppContainer]).
 *
 * IMPORTANTE: Para que el sistema operativo Android utilice esta clase personalizada
 * en lugar de la predeterminada, DEBE estar registrada en el archivo `AndroidManifest.xml`
 * dentro de la etiqueta `<application>` utilizando el atributo `android:name=".InventoryApplication"`.
 */
class InventoryApplication : Application() {

    /**
     * Instancia global del contenedor de dependencias.
     *
     * Se declara como `lateinit` (inicialización tardía) porque no puede ser
     * construida en el momento de su declaración; requiere que el contexto base de
     * la aplicación esté completamente creado.
     *
     * A través de esta variable, el resto de las clases (principalmente la fábrica
     * de ViewModels) podrán acceder a las instancias de los repositorios y bases de datos.
     */
    lateinit var container: AppContainer

    /**
     * Método del ciclo de vida invocado exactamente una vez cuando el proceso de la
     * aplicación arranca.
     */
    override fun onCreate() {
        super.onCreate()
        // Construye la implementación concreta del contenedor pasándole esta misma
        // clase como el Contexto (this), necesario para que Room pueda crear la base de datos.
        container = AppDataContainer(this)
    }
}