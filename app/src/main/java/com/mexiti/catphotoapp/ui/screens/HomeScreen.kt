package com.mexiti.catphotoapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.mexiti.catphotoapp.R
import com.mexiti.catphotoapp.model.DisneyCharacter
import com.mexiti.catphotoapp.viewmodel.DisneyUiState

@Composable
fun HomeScreen(
    disneyUiState: DisneyUiState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    when (disneyUiState) {
        is DisneyUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
        is DisneyUiState.Success -> PhotosListScreen(disneyUiState.photos, modifier.fillMaxSize(), contentPadding)
        is DisneyUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
    }
}

@Composable
fun PhotosListScreen(
    photos: List<DisneyCharacter>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
){
   LazyColumn(
       modifier = modifier,
       contentPadding = contentPadding,
       verticalArrangement = Arrangement.spacedBy(16.dp)
   ) {
       items(
           items = photos,
           key = { photo -> photo._id }
       ){
           photo -> DisneyPhotoCard(
               photo = photo,
               modifier = Modifier
                   .padding(horizontal = 16.dp)
                   .fillMaxWidth()
           )
       }
   }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.size(200.dp),
            painter = painterResource(R.drawable.loader),
            contentDescription = stringResource(R.string.loading)
        )
    }
}

@Composable
fun DisneyPhotoCard(photo: DisneyCharacter, modifier: Modifier = Modifier){
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column {
            AsyncImage(
                model = ImageRequest.Builder(context = LocalContext.current)
                    .data(photo.imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = photo.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.2f),
                error = painterResource(id = R.drawable.error_load),
                placeholder = painterResource(id = R.drawable.carga),
                contentScale = ContentScale.Crop
            )
            Text(
                text = photo.name ?: "Desconocido",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.error_load),
            contentDescription = null
        )
        Text(
            text = stringResource(R.string.error),
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        val mockData = DisneyCharacter(_id = 1, imageUrl = "https://static.wikia.nocookie.net/disney/images/d/d3/V_mickey_mouse.png", name = "Mickey Mouse")
        HomeScreen(DisneyUiState.Success(listOf(mockData)))
    }
}
