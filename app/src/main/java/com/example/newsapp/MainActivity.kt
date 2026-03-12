package com.example.newsapp

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.newsapp.ui.theme.NewsAppTheme
import kotlinx.coroutines.selects.select

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NewsApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

}
data class Noticia(
    val titulo: String,
    val imagenUrl: String
)

@Composable
fun NewsApp(modifier: Modifier = Modifier) {
    val listaNoticias = listOf(
        Noticia("El precidente de EE.UU. no muestra signos de arrepentimiento...", "https://cdn.forbes.com.mx/2025/01/trump-1280x720.jpg"),
        Noticia("Bañarse en la pisciona del desierto de cleopatra", "https://static.wikia.nocookie.net/amor-de-otro-mundo/images/b/b0/Cleopatra.png/revision/latest/thumbnail/width/360/height/360?cb=20221211124811&path-prefix=es"),
        Noticia("Gigantes tecnologicos apuestan por la IA", "https://www.networkworld.com/wp-content/uploads/2025/05/3609889-0-37197200-1748236726-AI-networking-2-1.jpg?quality=50&strip=all"),
        Noticia("El rover de Marte envia nuevos datos", "https://josevicentediaz.com/wp-content/uploads/2014/09/matt.jpg"),
    )

    Column(
        modifier= Modifier
            .padding(vertical = 40.dp)
            .fillMaxSize()
    ) {
        SearchBar()
        NewsTabsSection()
        news(lista = listaNoticias)
        Text(
            text = "Alrededor del mundo",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier.padding(start = 16.dp, top = 5.dp, bottom = 15.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .height(500.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(listaNoticias.size) { index ->
                NewsCard(noticia = listaNoticias[index])
            }
        }

    }
}
@Composable
fun NewsTabsSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Noticias", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Box(modifier = Modifier.width(40.dp).height(4.dp).background(Color(0xFF4D639F)))
        }
        Text("Eventos", color = Color.LightGray, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Clima", color = Color.LightGray, fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}
@Composable
fun SearchBar() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(50.dp)),
        placeholder = { Text("Buscar") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        shape = RoundedCornerShape(50.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF4D639F),
            unfocusedBorderColor = Color.LightGray
        )
    )
}

@Composable
fun NewsCard(noticia: Noticia) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(25.dp))
            .background(Color.LightGray)


    ){
        AsyncImage(
            model = noticia.imagenUrl,
            contentDescription = "Imagen de la noticia",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(125.dp)
                .background(color = Color.LightGray,shape = RoundedCornerShape(25.dp))
                .align(Alignment.BottomCenter)
                .padding(10.dp)



        ){
            Text(
                text = noticia.titulo,
                color = Color.Black,
                fontWeight = FontWeight.Bold

            )

        }
    }
}
@Composable
fun news(lista: List<Noticia>) {
    Column(modifier = Modifier.padding(start = 16.dp, bottom = 16.dp)) {
        Text("Ultimas noticias", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(lista.size) {index ->
                val noticia = lista[index]
                Box(
                    modifier = Modifier
                        .size(width = 280.dp, height = 180.dp)
                        .clip(RoundedCornerShape(25.dp))
                        .background(Color(0xFF654CF6))
                        .padding(20.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp),
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Text(
                            text = noticia.titulo,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "febrero 08 - 2024",
                            color = Color.White,
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp
                        )
                    }

                }
            }
        }
    }
}
@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun GreetingPreview() {
    NewsAppTheme {
        Greeting("Android")
        NewsApp()
    }
}