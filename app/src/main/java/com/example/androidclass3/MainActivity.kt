package com.example.androidclass3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.androidclass3.ui.theme.AndroidClass3Theme

object Screen {
    const val LIST = "list_screen"
    const val DETAIL = "detail_screen/{itemId}"
    const val SETTINGS = "settings_screen"

    fun detailRoute(itemId: Int) = "detail_screen/$itemId"
}

data class ProductItem(
    val id: Int,
    val title: String,
    val subtitle: String,
    val price: String,
    val sizes: List<String>,
    val imageResIds: List<Int>
) {
    val mainImageResId: Int
        get() = imageResIds.firstOrNull() ?: 0
}

val sampleItems = listOf(
    ProductItem(
        id = 1,
        title = "ChainSaw Man Poster",
        subtitle = "POSTERS",
        price = "$24.00",
        sizes = listOf("S", "M", "L", "XL"),
        imageResIds = listOf(
            R.drawable.p1_chainsaw_1,
            R.drawable.p1_chainsaw_2,
            R.drawable.p1_chainsaw_3
        )
    ),
    ProductItem(
        id = 2,
        title = "One Piece Poster",
        subtitle = "POSTERS",
        price = "$15.00",
        sizes = listOf("XS", "S", "M", "L"),
        imageResIds = listOf(
            R.drawable.p2_one_piece_1,
            R.drawable.p2_one_piece_2,
            R.drawable.p2_one_piece_3
        )
    ),
    ProductItem(
        id = 3,
        title = "Berserk Poster",
        subtitle = "POSTERS",
        price = "$55.00",
        sizes = listOf("S", "M", "L"),
        imageResIds = listOf(
            R.drawable.p3_berserk_1,
            R.drawable.p3_berserk_2,
            R.drawable.p3_berserk_3
        )
    ),
    ProductItem(
        id = 4,
        title = "Oyasumi Punpun Poster",
        subtitle = "POSTERS",
        price = "$28.00",
        sizes = listOf("M", "L", "XL"),
        imageResIds = listOf(
            R.drawable.p4_punpun_1,
            R.drawable.p4_punpun_2,
            R.drawable.p4_punpun_3
        )
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // 💡 Forzamos el uso del tema oscuro definido
            AndroidClass3Theme(darkTheme = true) {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Surface usará el color de fondo definido en el tema (Color.Black)
    Surface(color = MaterialTheme.colorScheme.background) {
        NavHost(
            navController = navController,
            startDestination = Screen.LIST
        ) {
            composable(Screen.LIST) {
                ProductListScreen(
                    onItemClick = { itemId ->
                        navController.navigate(Screen.detailRoute(itemId))
                    }
                )
            }

            composable(
                route = Screen.DETAIL,
                arguments = listOf(
                    navArgument("itemId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
                DetailScreen(
                    itemId = itemId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}

// --- Componentes para la Pantalla de Lista ---

@Composable
fun ProductGridItem(item: ProductItem, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(180.dp)
            .clickable(onClick = onClick)
            .padding(4.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f) // Imagen cuadrada
                .background(Color(0xFFFFE0B2), RoundedCornerShape(4.dp)) // Fondo camel/beige para el póster
                .clip(RoundedCornerShape(4.dp))
        ) {
            Image(
                painter = painterResource(id = item.mainImageResId),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Icono de corazón (Favorito)
            Icon(
                Icons.Filled.Favorite,
                contentDescription = "Favorito",
                tint = Color.Red,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .size(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = item.title,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onBackground // Blanco en modo oscuro
        )
        Text(
            text = item.price,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground // Blanco en modo oscuro
        )
    }
}

@Composable
fun BottomNavBar() {
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.surface, // Gris oscuro/negro
        modifier = Modifier.height(64.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Iconos ahora usan onSurface (blanco)
            Icon(Icons.Default.Menu, contentDescription = "Departamento", modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onSurface)
            Icon(Icons.Default.Search, contentDescription = "Buscar", modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onSurface)
            Icon(Icons.Default.FavoriteBorder, contentDescription = "Favoritos", modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onSurface)
            Icon(Icons.Default.Person, contentDescription = "Perfil", modifier = Modifier.size(24.dp), tint = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(onItemClick: (Int) -> Unit) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background, // Fondo negro
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("POSTERS", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface) // Texto blanco
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { /* Atrás */ }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás", tint = MaterialTheme.colorScheme.onSurface) // Icono blanco
                    }
                },
                actions = {
                    IconButton(onClick = { /* Acción de corazón/favorito */ }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favoritos", tint = Color.LightGray)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface) // Gris oscuro/negro para Top Bar
            )
        },
        bottomBar = { BottomNavBar() }
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background) // Asegura fondo negro
        ) {
            // Barra de DEPARTAMENTO y FILTRO & ORDENAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(modifier = Modifier.clickable { /* Abrir Departamento */ }) {
                    Text("DEPARTMENT", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground) // Texto blanco
                    Icon(Icons.Default.Menu, contentDescription = "Departamento", modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onBackground) // Icono blanco
                }
                Row(modifier = Modifier.clickable { /* Abrir Filtro */ }) {
                    Text("FILTER & SORT", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground) // Texto blanco
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Filtro", modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onBackground) // Icono blanco
                }
            }

            // Cuadrícula de Productos
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val pairs = sampleItems.chunked(2)
                items(pairs) { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        rowItems.forEach { item ->
                            ProductGridItem(item = item, onClick = { onItemClick(item.id) })
                        }
                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.width(180.dp).padding(4.dp))
                        }
                    }
                }
            }
        }
    }
}


// --- Componentes para la Pantalla de Detalle ---

@Composable
fun SizeSelector(sizes: List<String>, selectedSize: String, onSizeSelected: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        sizes.forEach { size ->
            val isSelected = size == selectedSize
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    // Fondo invertido para el modo oscuro
                    .background(if (isSelected) Color.White else Color.Black, CircleShape)
                    .border(1.dp, Color.Gray, CircleShape)
                    .clickable { onSizeSelected(size) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = size,
                    // Texto invertido
                    color = if (isSelected) Color.Black else Color.White,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(itemId: Int, onNavigateBack: () -> Unit) {
    val item = remember { sampleItems.find { it.id == itemId } }

    if (item == null) {
        Text("Producto no encontrado", modifier = Modifier.fillMaxSize().padding(16.dp))
        return
    }

    var selectedSize by remember { mutableStateOf(item.sizes.first()) }
    val selectedImageIndex = remember { mutableIntStateOf(0) }
    val currentImageResId = item.imageResIds.getOrElse(selectedImageIndex.intValue) { 0 }

    // El color de fondo del TopBar/Imagen se mantiene para el efecto "camel"
    val topBackgroundColor = Color(0xFFFFE0B2)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background, // Fondo negro principal
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background) // Fondo negro para la caja del botón
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = { /* Añadir a la bolsa */ },
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(56.dp),
                    // Usa el color primario azul definido en el tema
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Add to Bag", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 🖼️ Sección de Imagen con Fondo de Color (Se mantiene el fondo claro para el efecto de la imagen)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .background(topBackgroundColor)
            ) {
                Image(
                    painter = painterResource(id = currentImageResId),
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 64.dp)
                )

                // ⬆️ Top Bar de Detalle (Simulada para quedar sobre la imagen)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                        .height(56.dp)
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onNavigateBack) {
                        // Icono negro sobre fondo claro
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás", tint = Color.Black)
                    }
                    IconButton(onClick = { /* Toggle Favorito */ }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorito", tint = Color.Red)
                    }
                }

                // Puntos Indicadores del Carrusel
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.imageResIds.forEachIndexed { index, _ ->
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index == selectedImageIndex.intValue) Color.White else Color.Gray
                                )
                                .clickable { selectedImageIndex.intValue = index }
                        )
                    }
                }
            }

            // 📝 Sección de Información del Producto (Fondo oscuro)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background) // Fondo negro
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.LightGray // Gris claro para el subtítulo
                )
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.onBackground // Blanco
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Size: ${selectedSize}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onBackground // Blanco
                    )
                    Text(
                        text = item.price,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = MaterialTheme.colorScheme.onBackground // Blanco
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                SizeSelector(
                    sizes = item.sizes,
                    selectedSize = selectedSize,
                    onSizeSelected = { selectedSize = it }
                )
            }
        }
    }
}