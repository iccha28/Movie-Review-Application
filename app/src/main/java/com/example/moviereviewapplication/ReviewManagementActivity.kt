package com.example.moviereviewapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

class ReviewManagementActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReviewManagementScreen()
        }
    }
}

@Composable
fun ReviewManagementScreen() {
    val context = LocalContext.current
    val database = FirebaseHelper.database.child("reviews")

    var user by remember { mutableStateOf("") }
    var movieTitle by remember { mutableStateOf("") }
    var reviewText by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }
    var editingReviewId by remember { mutableStateOf<String?>(null) }

    val reviews = remember { mutableStateListOf<Review>() }

    // Read Reviews
    LaunchedEffect(Unit) {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                reviews.clear()
                for (child in snapshot.children) {
                    val review = child.getValue(Review::class.java)
                    if (review != null) {
                        reviews.add(review)
                    }
                }
            }
            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Review Management", fontSize = 24.sp, color = Color.Blue)
        
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = user, onValueChange = { user = it }, label = { Text("User Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = movieTitle, onValueChange = { movieTitle = it }, label = { Text("Movie Title") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = reviewText, onValueChange = { reviewText = it }, label = { Text("Review Text") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = rating, onValueChange = { rating = it }, label = { Text("Rating (1-5)") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (user.isNotBlank() && reviewText.isNotBlank()) {
                    val id = editingReviewId ?: database.push().key ?: ""
                    val review = Review(id, user, movieTitle, rating.toIntOrNull() ?: 0, reviewText)
                    database.child(id).setValue(review).addOnCompleteListener {
                        if (it.isSuccessful) {
                            Toast.makeText(context, if (editingReviewId == null) "Review Added" else "Review Updated", Toast.LENGTH_SHORT).show()
                            user = ""; movieTitle = ""; reviewText = ""; rating = ""; editingReviewId = null
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
        ) {
            Text(if (editingReviewId == null) "Add Review" else "Update Review")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(reviews) { review ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${review.movieTitle} - ${review.rating}⭐", fontSize = 18.sp)
                            Text("By: ${review.user}", color = Color.Gray, fontSize = 14.sp)
                            Text(review.reviewText, fontSize = 16.sp)
                        }
                        IconButton(onClick = {
                            user = review.user
                            movieTitle = review.movieTitle
                            reviewText = review.reviewText
                            rating = review.rating.toString()
                            editingReviewId = review.id
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Blue)
                        }
                        IconButton(onClick = {
                            database.child(review.id).removeValue().addOnCompleteListener {
                                if (it.isSuccessful) Toast.makeText(context, "Review Deleted", Toast.LENGTH_SHORT).show()
                            }
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                        }
                    }
                }
            }
        }
    }
}
