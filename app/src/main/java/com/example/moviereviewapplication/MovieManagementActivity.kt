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

class MovieManagementActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MovieManagementScreen()
        }
    }
}

@Composable
fun MovieManagementScreen() {
    val context = LocalContext.current
    val database = FirebaseHelper.database.child("movies")

    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }
    var editingMovieId by remember { mutableStateOf<String?>(null) }

    val movies = remember { mutableStateListOf<Movie>() }

    // Read Movies
    LaunchedEffect(Unit) {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                movies.clear()
                for (child in snapshot.children) {
                    val movie = child.getValue(Movie::class.java)
                    if (movie != null) {
                        movies.add(movie)
                    }
                }
            }
            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Movie Management", fontSize = 24.sp, color = Color.Red)
        
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = rating, onValueChange = { rating = it }, label = { Text("Rating") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotBlank() && category.isNotBlank()) {
                    val id = editingMovieId ?: database.push().key ?: ""
                    val movie = Movie(id, title, category, description, rating.toDoubleOrNull() ?: 0.0)
                    database.child(id).setValue(movie).addOnCompleteListener {
                        if (it.isSuccessful) {
                            Toast.makeText(context, if (editingMovieId == null) "Added" else "Updated", Toast.LENGTH_SHORT).show()
                            title = ""; category = ""; description = ""; rating = ""; editingMovieId = null
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text(if (editingMovieId == null) "Add Movie" else "Update Movie")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(movies) { movie ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(movie.title, fontSize = 18.sp)
                            Text(movie.category, color = Color.Gray)
                        }
                        IconButton(onClick = {
                            title = movie.title
                            category = movie.category
                            description = movie.description
                            rating = movie.rating.toString()
                            editingMovieId = movie.id
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Blue)
                        }
                        IconButton(onClick = {
                            database.child(movie.id).removeValue().addOnCompleteListener {
                                if (it.isSuccessful) Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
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
