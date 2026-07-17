package com.example.moviereviewapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviereviewapplication.ui.theme.MovieReviewApplicationTheme
import kotlinx.coroutines.launch

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MovieReviewApplicationTheme {
                DashboardScreen()
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    val context = LocalContext.current

    val movies = listOf(
        Movie("1", "Avenger", "Action", "The Avengers is an action superhero movie where Iron Man, " + "Captain America, Thor, Hulk, Black Widow and Hawkeye join together to save the Earth from Loki.", 9.1, R.drawable.avenger),
        Movie("2", "Batman", "Action", "When the Riddler, a sadistic serial killer, begins murdering key political figures in Gotham, Batman is forced to investigate the city's hidden corruption.", 8.9, R.drawable.batman),
        Movie("3", "Joker", "Drama", "In Gotham City, mentally troubled comedian Arthur Fleck is disregarded and mistreated by society. He then embarks on a downward spiral of revolution and bloody crime.", 9.0, R.drawable.joker),
        Movie("4", "Interstellar", "Sci-Fi", "When Earth becomes uninhabitable in the future, a farmer and ex-NASA pilot, Joseph Cooper, is tasked to pilot a spacecraft, along with a team of researchers, to find a new planet for humans.", 9.5, R.drawable.interstellar),
        Movie("5", "Inception", "Sci-Fi", "A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.", 9.3, R.drawable.inception),
    )

    var isHorizontal by remember { mutableStateOf(value = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {
                Text(
                    text = "🎬 CineVerse",
                    color = Color(0xFFFF6E6E), // Lighter red for better contrast
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Discover • Review • Share",
                    color = Color.White,
                    fontSize = 13.sp
                )
            }

            // Action icons
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = {
                        val intent = Intent(context, FavouriteActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .background(Color(0xFF1E293B), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Favourites",
                        tint = Color.Red
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFF1E293B), CircleShape)
                        .clickable { isHorizontal = !isHorizontal },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isHorizontal) "▦" else "☰",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Management Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { context.startActivity(Intent(context, MovieManagementActivity::class.java)) },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Manage Movies", fontSize = 12.sp)
            }
            Button(
                onClick = { context.startActivity(Intent(context, ReviewManagementActivity::class.java)) },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Manage Reviews", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (isHorizontal) {
            HorizontalMovieList(movies)
        } else {
            GridMovieList(movies)
        }
    }
}



@Composable
fun HorizontalMovieList(movies: List<Movie>) {

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {

        LazyRow(
            state = listState,
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 15.dp, vertical = 5.dp)
        ) {
            items(movies) { movie ->
                MovieCard(
                    movie = movie,
                    modifier = Modifier.width(160.dp),
                    imageHeight = 130.dp,
                    compact = true
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 2.dp)
                .size(32.dp)
                .background(Color.Black.copy(alpha = 0.55f), CircleShape)
                .clickable {
                    coroutineScope.launch {
                        val target = (listState.firstVisibleItemIndex - 1).coerceAtLeast(0)
                        listState.animateScrollToItem(target)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text("◀", color = Color.White, fontSize = 14.sp, textAlign = TextAlign.Center)
        }

        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 2.dp)
                .size(32.dp)
                .background(Color.Black.copy(alpha = 0.55f), CircleShape)
                .clickable {
                    coroutineScope.launch {
                        val target = (listState.firstVisibleItemIndex + 1)
                            .coerceAtMost(movies.lastIndex)
                        listState.animateScrollToItem(target)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text("▶", color = Color.White, fontSize = 14.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun GridMovieList(movies: List<Movie>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 15.dp, vertical = 5.dp)
    ) {
        items(movies) { movie ->
            MovieCard(
                movie = movie,
                modifier = Modifier.fillMaxWidth(),
                imageHeight = 140.dp,
                compact = true
            )
        }
    }
}

@Composable
fun MovieCard(
    movie: Movie,
    modifier: Modifier = Modifier,
    imageHeight: androidx.compose.ui.unit.Dp = 180.dp,
    compact: Boolean = false
) {
    val context = LocalContext.current

    Card(
        modifier = modifier.wrapContentHeight(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        )
    ) {

        Column {

            Image(
                painter = painterResource(id = movie.imageRes),
                contentDescription = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(imageHeight),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(if (compact) 10.dp else 14.dp)
            ) {

                Text(
                    text = movie.title,
                    color = Color.White,
                    fontSize = if (compact) 16.sp else 20.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = movie.category,
                    color = Color.LightGray,
                    fontSize = if (compact) 12.sp else 15.sp
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = "⭐ ${movie.rating}",
                    color = Color.Yellow,
                    fontSize = if (compact) 12.sp else 15.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        val intent = Intent(context, MovieDetailsActivity::class.java)
                        intent.putExtra("MOVIE_TITLE", movie.title)
                        intent.putExtra("MOVIE_RATING", movie.rating.toString())
                        intent.putExtra("MOVIE_CATEGORY", movie.category)
                        intent.putExtra("MOVIE_DESCRIPTION", movie.description)
                        intent.putExtra("MOVIE_IMAGE", movie.imageRes)
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF881337) // Darker red for accessibility
                    ),
                    contentPadding = PaddingValues(vertical = if (compact) 6.dp else 10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Details",
                        fontSize = if (compact) 11.sp else 13.sp,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 427, heightDp = 952)
@Composable
fun DashboardScreenPreview() {
    MovieReviewApplicationTheme {
        DashboardScreen()
    }
}