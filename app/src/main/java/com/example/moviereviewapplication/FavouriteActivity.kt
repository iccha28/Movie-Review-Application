package com.example.moviereviewapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviereviewapplication.ui.theme.MovieReviewApplicationTheme

class FavouriteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MovieReviewApplicationTheme {
                FavouriteScreen { finish() }
            }
        }
    }
}

@Composable
fun FavouriteScreen(onBackClick: () -> Unit) {
    val favouriteMovies = listOf(
        Movie(
            "1",
            "Avengers",
            "Action",
            "Earth's mightiest heroes must come together and learn to fight as a team.",
            9.1,
            R.drawable.avenger
        ),
        Movie(
            "2",
            "Batman",
            "Action",
            "The Batman is a 2022 American superhero film based on the DC Comics character Batman.",
            8.9,
            R.drawable.batman
        ),
        Movie(
            "3",
            "Joker",
            "Drama / Thriller",
            "In Gotham City, mentally troubled comedian Arthur Fleck is disregarded and mistreated by society, sending him down a path of chaos and transforming him into the criminal mastermind known as the Joker.",
            8.4,
            R.drawable.joker
        ),
        Movie(
            "4",
            "Inception",
            "Sci-Fi / Thriller",
            "A skilled thief who steals secrets through dream-sharing technology is offered a chance to have his criminal history erased by planting an idea into a target's subconscious.",
            8.8,
            R.drawable.inception
        ),
        Movie(
            "5",
            "Interstellar",
            "Sci-Fi",
            "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.",
            9.5,
            R.drawable.interstellar
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
    ) {
        Text(
            text = "❤️ Favourite Movies",
            color = Color(0xFFFF6E6E),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(favouriteMovies) { movie ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1E293B)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(movie.imageRes),
                            contentDescription = movie.title,
                            modifier = Modifier.size(90.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.width(15.dp))

                        Column {
                            Text(
                                text = movie.title,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                            Text(
                                text = movie.category,
                                color = Color.LightGray
                            )
                            Text(
                                text = "⭐ ${movie.rating}",
                                color = Color.Yellow
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF881337)
            )
        ) {
            Text("Back")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavouriteScreenPreview() {
    MovieReviewApplicationTheme {
        FavouriteScreen(onBackClick = {})
    }
}
