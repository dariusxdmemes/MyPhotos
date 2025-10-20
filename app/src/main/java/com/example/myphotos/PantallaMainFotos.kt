package com.example.myphotos

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun PantallaMainFotos(modifier: Modifier) {

    var selectedTatto by remember {
        mutableStateOf<TattooData?>(null)
    }

    Column(modifier = Modifier
        .padding(top = 30.dp)
    ) {
        LazyRowFotos(
            onImageSelected = { tattoo ->
                selectedTatto = tattoo
            }
        )

        selectedTatto?.let { tattoo ->
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(tattoo.urlFoto)
                    .build(),
                contentDescription = tattoo.contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .clickable { selectedTatto = null }
            )
        }
    }
}

@Composable
fun LazyRowFotos(onImageSelected: (TattooData) -> Unit) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(getImagenes()) { tattoo ->
            ItemTattoo(tattoo = tattoo) {
                onImageSelected(it)
            }
        }
    }
}

fun getImagenes(): List<TattooData> {
    return listOf(
        TattooData(
            "tattoo1",
            "primera imagen",
            "https://i.pinimg.com/1200x/5d/fd/4f/5dfd4f40f59e199d857509401f7ef3f0.jpg"
        ),
        TattooData(
            "tattoo2",
            "segunda imagen",
            "https://i.pinimg.com/736x/b9/f3/79/b9f3790486810fc8bedfc4ab93587e24.jpg"
        ),
        TattooData(
            "tattoo3",
            "tercera imagen",
            "https://i.pinimg.com/1200x/5c/00/c6/5c00c659e6f91b73f40700847a5a3a4a.jpg"
        ),
        TattooData(
            "tattoo4",
            "cuarta imagen",
            "https://i.pinimg.com/1200x/62/f6/d1/62f6d181b4b8de4ec8d11d443ed4ff26.jpg"
        ),
        TattooData(
            "tattoo5",
            "quinta imagen",
            "https://i.pinimg.com/736x/5c/2c/b1/5c2cb1ab6fde1d2c0d97cb2c5eaa8a8b.jpg"
        ),
        TattooData(
            "tattoo6",
            "sexta imagen",
            "https://i.pinimg.com/1200x/45/ba/56/45ba56fac7b9eb798b9d26d1886e15bf.jpg"
        )
    )
}

@Composable
fun ItemTattoo(tattoo: TattooData, onItemSelected: (TattooData) -> Unit) {
    Card(
        border = BorderStroke(2.dp, Color.Black),
        modifier = Modifier.width(200.dp)
            .clickable {
                onItemSelected(tattoo)
            }
    ) {
        Column {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(tattoo.urlFoto)
                    .build(),
                contentDescription = tattoo.contentDescription,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .fillMaxWidth().size(100.dp)
            )
            Text(
                text = tattoo.imageName,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
            )
            Text(
                text = tattoo.contentDescription,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
            )
        }
    }
}