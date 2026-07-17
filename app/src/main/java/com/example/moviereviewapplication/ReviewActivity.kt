package com.example.moviereviewapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

class ReviewActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Movie title passed from the previous screen (e.g. DetailsActivity)
        val movieTitle = intent.getStringExtra("MOVIE_TITLE") ?: "Unknown Movie"

        setContent {
            ReviewScreen(
                movieTitle = movieTitle,
                onSubmit = { rating, reviewText ->
                    // TODO: save (rating, reviewText) to your database / API here
                    val intent = Intent(this, SearchActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    startActivity(intent)
                    finish()
                }
            )
        }
    }
}

@Composable
fun ReviewScreen(
    movieTitle: String = "Sample Movie",
    onSubmit: (rating: Int, reviewText: String) -> Unit = { _, _ -> }
) {
    val context = LocalContext.current
    var rating by remember { mutableStateOf(0) }
    var reviewText by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Write a Review",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red
            )

            Text(
                text = movieTitle,
                fontSize = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Star rating row
            Row(horizontalArrangement = Arrangement.Center) {
                for (i in 1..5) {
                    Text(
                        text = if (i <= rating) "★" else "☆",
                        fontSize = 36.sp,
                        color = Color.Red,
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable { rating = i }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = reviewText,
                onValueChange = { reviewText = it },
                label = { Text("Your review") },
                placeholder = { Text("What did you think of this movie?") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "Review submitted for $movieTitle", Toast.LENGTH_SHORT).show()
                    onSubmit(rating, reviewText)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(size = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                enabled = rating > 0 && reviewText.isNotBlank()
            ) {
                Text(
                    text = "Submit Review",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReviewScreenPreview() {
    ReviewScreen(movieTitle = "Interstellar")
}