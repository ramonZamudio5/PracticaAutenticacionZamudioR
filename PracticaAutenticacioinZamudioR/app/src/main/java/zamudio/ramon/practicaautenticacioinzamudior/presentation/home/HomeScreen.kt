package zamudio.ramon.practicaautenticacioinzamudior.presentation.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import zamudio.ramon.practicaautenticacioinzamudior.presentation.model.Artist
import zamudio.ramon.practicaautenticacioinzamudior.ui.theme.Black
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = HomeViewModel(),
    auth: FirebaseAuth,
    onSignOut: () -> Unit = {}
) {
    val artists = viewModel.artists.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Popular Artist",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.padding(16.dp)
        )

        LazyRow {
            items(artists.value) { artist ->
                ArtistItem(artist)
            }
        }
    }
}

@Composable
fun ArtistItem(artist: Artist) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = 8.dp)
    ) {
        AsyncImage(
            model = artist.image,
            contentDescription = "Artist Image",
            modifier = Modifier.size(100.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(text = artist.name ?: "Unknown", color = Color.White)
    }
}