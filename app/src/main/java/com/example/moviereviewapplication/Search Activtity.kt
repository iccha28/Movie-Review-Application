package com.example.moviereviewapplication
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.moviereviewapplication.ui.theme.MovieReviewApplicationTheme

class SearchActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SearchScreen()
        }
    }
}


@Composable
fun SearchScreen() {

    val context = LocalContext.current

    var searchText by remember {
        mutableStateOf("")
    }

    val movies = listOf(

        Movie(
            "1",
            "Avengers",
            "Action",
            "Earth's mightiest heroes save the world.",
            9.1,
            R.drawable.avenger
        ),

        Movie(
            "2",
            "Batman",
            "Action",
            "The Dark Knight fights crime in Gotham.",
            8.9,
            R.drawable.batman
        ),

        Movie(
            "3",
            "Joker",
            "Drama",
            "Arthur Fleck becomes Joker.",
            9.0,
            R.drawable.joker
        ),

        Movie(
            "4",
            "Interstellar",
            "Sci-Fi",
            "A journey through space and time.",
            9.5,
            R.drawable.interstellar
        ),

        Movie(
            "5",
            "Inception",
            "Sci-Fi",
            "Dream inside another dream.",
            9.3,
            R.drawable.inception
        )
    )

    val filteredMovies = movies.filter {
        it.title.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Search Movies",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            label = {
                Text("Search Movie")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(filteredMovies) { movie ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {

                            val intent = Intent(context, MovieDetailsActivity::class.java)
                            intent.putExtra("MOVIE_TITLE", movie.title)
                            intent.putExtra("MOVIE_RATING", movie.rating.toString())
                            intent.putExtra("MOVIE_CATEGORY", movie.category)
                            intent.putExtra("MOVIE_DESCRIPTION", movie.description)
                            intent.putExtra("MOVIE_IMAGE", movie.imageRes)
                            context.startActivity(intent)

                        },
                    shape = RoundedCornerShape(15.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Image(
                            painter = painterResource(movie.imageRes),
                            contentDescription = movie.title,
                            modifier = Modifier.size(100.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.width(15.dp))

                        Column {

                            Text(
                                text = movie.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )

                            Text(movie.category)

                            Text("⭐ ${movie.rating}")

                        }

                    }

                }

            }

        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                val intent = Intent(context, ProfileActivity::class.java)
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = androidx.compose.ui.graphics.Color.Red
            )
        ) {
            Text("Next")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchScreenPreview() {
    MovieReviewApplicationTheme {
        SearchScreen()
    }
}