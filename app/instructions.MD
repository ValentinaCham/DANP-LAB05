Basándose en el documento proporcionado para el **Laboratorio 5: UI Modular: Componentes
Reutilizables** , aquí tienes de forma estructurada todas las líneas de código del proyecto base
(organizadas por archivos) y las tareas/preguntas que se deben desarrollar al final.

# I. CÓDIGO A IMPLEMENTAR (Estructura del Proyecto Base)

1. Archivo de Configuración de Dependencias (build.gradle de módulo)
   Groovy
   implementation(libs.androidx.core.ktx)
   implementation(libs.androidx.lifecycle.runtime.ktx)
   implementation(libs.androidx.activity.compose)
   implementation(platform(libs.androidx.compose.bom))
   implementation(libs.androidx.ui)
   implementation(libs.androidx.ui.graphics)
   implementation(libs.androidx.ui.tooling.preview)
   implementation(libs.androidx.material3)
   testImplementation(libs.junit)
   androidTestImplementation(libs.androidx.junit)
   androidTestImplementation(libs.androidx.espresso.core)
   androidTestImplementation(platform(libs.androidx.compose.bom))
   androidTestImplementation(libs.androidx.ui.test.junit4)
   debugImplementation(libs.androidx.ui.tooling)
   debugImplementation(libs.androidx.ui.test.manifest)
   implementation(libs.androidx.navigation.compose)
   implementation(libs.material3)
2. Modelo de Datos (Product.kt)
   Kotlin
   package com.example.modularstore.model
   data class Product(
   val id: Int,
   val name: String,
   val description: String,
   val price: Double
   )


## 3. Componentes Reutilizables (ui/components/)

```
● AppToolbar.kt
Kotlin
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppToolbar(
title: String
) {
TopAppBar(
title = { Text(title) }
)
}
● AppButton.kt
Kotlin
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
@Composable
fun AppButton(
text: String,
modifier: Modifier = Modifier,
onClick: () -> Unit
) {
Button(
onClick = onClick,
modifier = modifier
) {
Text(text)
}
}
● ProductCard.kt
Kotlin
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
```

import androidx.compose.ui.unit.dp
import com.example.modularstore.model.Product
@Composable
fun ProductCard(
product: Product,
onViewDetail: (Product) -> Unit
) {
Card(
modifier = Modifier
.fillMaxWidth()
.padding(8.dp)
) {
Column(
modifier = Modifier.padding(16.dp)
) {
Text(
text = product.name,
style = MaterialTheme.typography.titleLarge
)
Spacer(modifier = Modifier.height(8.dp))
Text(product.description)
Spacer(modifier = Modifier.height(8.dp))
Text(
text = "$${product.price}"
)
Spacer(modifier = Modifier.height(12.dp))
AppButton(
text = "Ver detalle"
) {
onViewDetail(product)
}
}
}
}
● **ThemeSelector.kt**
Kotlin
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


```
import com.example.modularstore.ui.theme.AppThemeMode
@Composable
fun ThemeSelector(
onThemeSelected: (AppThemeMode) -> Unit
) {
Row(
modifier = Modifier.fillMaxWidth(),
horizontalArrangement = Arrangement.SpaceEvenly
) {
AppButton(text = "Blue") { onThemeSelected(AppThemeMode.BLUE) }
AppButton(text = "Green") { onThemeSelected(AppThemeMode.GREEN) }
AppButton(text = "Purple") { onThemeSelected(AppThemeMode.PURPLE) }
}
}
```
## 4. Pantallas (ui/screens/)

```
● HomeScreen.kt
Kotlin
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.modularstore.model.Product
import com.example.modularstore.ui.components.AppToolbar
import com.example.modularstore.ui.components.ProductCard
import com.example.modularstore.ui.components.ThemeSelector
@Composable
fun HomeScreen(
navController: NavController,
onThemeChange: (String) -> Unit
) {
val products = remember {
listOf(
Product(1, "Laptop Gamer", "RTX 4070 + Ryzen 9", 2500.0),
Product(2, "Mechanical Keyboard", "RGB Switch Blue", 120.0),
Product(3, "Gaming Mouse", "16000 DPI", 75.0)
)
```

### }

Column {
AppToolbar(title = "Modular Store")
Spacer(modifier = Modifier.height(12.dp))
ThemeSelector { onThemeChange(it.name) }
LazyColumn {
items(products) { product ->
ProductCard(product = product) {
navController.navigate("detail/${it.name}/${it.price}")
}
}
}
}
}
● **DetailScreen.kt**
Kotlin
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.modularstore.ui.components.AppToolbar
@Composable
fun DetailScreen(
name: String,
price: String
) {
Column {
AppToolbar(title = "Detalle")
Column(
modifier = Modifier.padding(16.dp)
) {
Text(
text = name,
style = MaterialTheme.typography.headlineMedium
)
Spacer(modifier = Modifier.height(12.dp))
Text(
text = "Precio: $$price",
style = MaterialTheme.typography.titleLarge
)


### }

### }

### }

5. Enrutamiento / Navegación (navigation/AppNavigation.kt)
   Kotlin
   import androidx.compose.runtime.Composable
   import androidx.navigation.compose.*
   import com.example.modularstore.ui.screens.*
   @Composable
   fun AppNavigation(
   onThemeChange: (String) -> Unit
   ) {
   val navController = rememberNavController()
   NavHost(
   navController = navController,
   startDestination = "home"
   ) {
   composable("home") {
   HomeScreen(navController, onThemeChange)
   }
   composable("detail/{name}/{price}") { backStack ->
   val name = backStack.arguments?.getString("name") ?: ""
   val price = backStack.arguments?.getString("price") ?: ""
   DetailScreen(name, price)
   }
   }
   }

## 6. Sistema de Diseño / Temas (ui/theme/)

```
● Color.kt
Kotlin
import androidx.compose.ui.graphics.Color
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)
val Purple40 = Color(0xFF6650a4)
```

val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
val BluePrimary = Color(0xFF1565C0)
val GreenPrimary = Color(0xFF2E7D32)
val PurplePrimary = Color(0xFF6A1B9A)
● **Theme.kt**
Kotlin
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
enum class AppThemeMode { BLUE, GREEN, PURPLE }
@Composable
fun ModularStoreTheme(
themeMode: AppThemeMode,
content: @Composable () -> Unit
) {
val colorScheme = when(themeMode) {
AppThemeMode.BLUE -> lightColorScheme(primary = BluePrimary)
AppThemeMode.GREEN -> lightColorScheme(primary = GreenPrimary)
AppThemeMode.PURPLE -> lightColorScheme(primary = PurplePrimary)
}
MaterialTheme(
colorScheme = colorScheme,
content = content
)
}
● **Type.kt**
Kotlin
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
val Typography = Typography(
bodyLarge = TextStyle(
fontFamily = FontFamily.Default,
fontWeight = FontWeight.Normal,
fontSize = 16.sp,
lineHeight = 24.sp,


```
letterSpacing = 0.5.sp
)
)
```
7. Actividad Principal (MainActivity.kt)
   Kotlin
   import android.os.Bundle
   import androidx.activity.ComponentActivity
   import androidx.activity.compose.setContent
   import androidx.compose.runtime.*
   import com.example.modularstore.navigation.AppNavigation
   import com.example.modularstore.ui.theme.*
   class MainActivity : ComponentActivity() {
   override fun onCreate(savedInstanceState: Bundle?) {
   super.onCreate(savedInstanceState)
   setContent {
   var currentTheme by remember { mutableStateOf(AppThemeMode.BLUE) }
   ModularStoreTheme(themeMode = currentTheme) {
   AppNavigation {
   currentTheme = when(it) {
   "GREEN" -> AppThemeMode.GREEN
   "PURPLE" -> AppThemeMode.PURPLE
   else -> AppThemeMode.BLUE
   } } } } } }

# II. TAREAS Y PREGUNTAS A DESARROLLAR (Sección AGREGAR)

Al final de la guía del laboratorio, se indica que debes expandir la aplicación resolviendo los
siguientes puntos prácticos:

1. **Nuevo componente CategoryCard:** Implementar un nuevo componente modular para
   categorías que reutilice de manera interna los componentes AppButton, Card y aplique
   parámetros mediante Modifier.
2. **Cuarto tema (libre):** Añadir una opción extra al sistema de cambio de temas
   personalizados donde cambies de forma libre los colores principales, el fondo de la app y


```
la tipografía.
```
3. **Pantalla Favoritos:** Desarrollar y maquetar una pantalla nueva para listar los productos
   favoritos.
4. **Pantalla de Carrito:** Crear e integrar una sección o pantalla dedicada al carrito de
   compras de la tienda.
5. **Búsqueda Dinámica (SearchBar):** Implementar un componente de barra de búsqueda
   funcional que permita filtrar dinámicamente los productos listados.
6. **Ampliación en Detalles:** Modificar la pantalla DetailScreen y el modelo de datos para
   añadir y renderizar de manera enriquecida más información del producto, incluyendo
   imágenes descriptivas y textos detallados.
