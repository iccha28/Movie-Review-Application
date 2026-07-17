package com.example.moviereviewapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

class MovieDetailsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val movieTitle = intent.getStringExtra("MOVIE_TITLE") ?: "Unknown"
        val movieRating = intent.getStringExtra("MOVIE_RATING") ?: "N/A"
        val movieCategory = intent.getStringExtra("MOVIE_CATEGORY") ?: "N/A"
        val movieDescription = intent.getStringExtra("MOVIE_DESCRIPTION") ?: ""
        val movieImageRes = intent.getIntExtra("MOVIE_IMAGE", R.drawable.avenger)

        setContent {
            MovieReviewApplicationTheme {
                MovieDetailsScreen(
                    movieTitle = movieTitle,
                    movieRating = movieRating,
                    movieCategory = movieCategory,
                    movieDescription = movieDescription,
                    movieImageRes = movieImageRes,
                    onBackClick = { finish() }
                )
            }
        }
    }
}

@Composable
fun MovieDetailsScreen(
    movieTitle: String = "Avengers",
    movieRating: String = "9.1",
    movieCategory: String = "Action",
    movieDescription: String = "The Avengers is an action superhero movie where Iron Man, Captain America, Thor, Hulk, Black Widow and Hawkeye join together to save the Earth from Loki.",
    movieImageRes: Int = R.drawable.avenger,
    onBackClick: () -> Unit = {}
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .verticalScroll(rememberScrollState())
    ) {

        Image(
            painter = painterResource(id = movieImageRes),
            contentDescription = movieTitle,
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = movieTitle,
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "⭐ Rating : $movieRating",
                color = Color.Yellow,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Category : $movieCategory",
                color = Color.LightGray,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Description",
                color = Color.Red,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = movieDescription,
                color = Color.White,
                fontSize = 17.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                onClick = {
                    // Add trailer logic here if needed
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                ),
                shape = RoundedCornerShape(15.dp)
            ) {
                Text("Watch Trailer")
            }

            Spacer(modifier = Modifier.height(15.dp))

            Button(
                onClick = {
                    val intent = Intent(context, ReviewActivity::class.java)
                    intent.putExtra("MOVIE_TITLE", movieTitle)
                    intent.putExtra("MOVIE_RATING", movieRating)
                    intent.putExtra("MOVIE_CATEGORY", movieCategory)
                    intent.putExtra("MOVIE_DESCRIPTION", movieDescription)
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE91E63)
                ),
                shape = RoundedCornerShape(15.dp)
            ) {
                Text("Write Review")
            }

            Spacer(modifier = Modifier.height(15.dp))

            Button(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray
                ),
                shape = RoundedCornerShape(15.dp)
            ) {
                Text("Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieDetailsScreenPreview() {
    MovieReviewApplicationTheme {
        MovieDetailsScreen()
    }
}