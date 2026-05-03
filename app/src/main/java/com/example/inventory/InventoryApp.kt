
package com.example.inventory

import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.inventory.ui.navigation.InventoryNavHost
import androidx.compose.material.icons.Icons

// (Asegúrate de tener los imports correspondientes de tu proyecto, como el paquete de recursos R)

/**
 * Composable de nivel superior (Top-level) que representa la raíz de la interfaz gráfica de la aplicación.
 *
 * Actúa como el contenedor principal para la jerarquía de vistas de Jetpack Compose.
 * Su responsabilidad clave es inicializar y recordar el estado del controlador de
 * navegación ([NavHostController]) para luego inyectarlo en el grafo de navegación ([InventoryNavHost]).
 *
 * @param navController El controlador de la navegación. Se inicializa por defecto utilizando
 *                      `rememberNavController()`, lo cual garantiza que el estado de la pila
 *                      de navegación (back stack) se preserve correctamente durante las recomposiciones.
 */
@Composable
fun InventoryApp(navController: NavHostController = rememberNavController()) {
    InventoryNavHost(navController = navController)
}

/**
 * Barra de aplicaciones superior (Top App Bar) personalizada y reutilizable para las pantallas.
 *
 * Utiliza el componente [CenterAlignedTopAppBar] de Material Design 3 para mostrar un
 * título centrado. Implementa una lógica condicional para renderizar un botón de navegación
 * de retroceso únicamente en las pantallas que lo requieran (por ejemplo, oculto en Home,
 * pero visible en Detalles).
 *
 * @param title El texto que se mostrará como título principal en la barra.
 * @param canNavigateBack Booleano que determina si se debe renderizar el icono de retroceso en
 *                        la esquina superior izquierda.
 * @param modifier Modificador opcional para aplicar ajustes de diseño a la barra.
 * @param scrollBehavior Define el comportamiento reactivo de la barra ante eventos de desplazamiento
 *                       (scroll) en el contenido principal de la pantalla (ej. colapsar al bajar).
 * @param navigateUp Función lambda que se invoca cuando el usuario presiona el botón de retroceso.
 *                   Normalmente se conecta a `navController.navigateUp()`.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventoryTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    navigateUp: () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = { Text(title) },
        modifier = modifier,
        scrollBehavior = scrollBehavior,
        navigationIcon = {
            // Renderizado condicional: El botón solo existe en el árbol de vistas si canNavigateBack es true
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button) // Asegúrate de tener este string en res/values/strings.xml
                    )
                }
            }
        }
    )
}