package com.example.moviereviewapplication



import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviereviewapplication.ui.theme.MovieReviewApplicationTheme

class SettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SettingsScreen()
        }
    }
}

@Composable
fun SettingsScreen() {

    val context = androidx.compose.ui.platform.LocalContext.current

    var notification by remember { mutableStateOf(value = true) }
    var darkMode by remember { mutableStateOf(value = false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .padding(20.dp),
    ) {

        Text(
            text = "⚙ Settings",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Notifications", color = Color.White)
            Switch(
                checked = notification,
                onCheckedChange = { notification = it }
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Dark Mode", color = Color.White)
            Switch(
                checked = darkMode,
                onCheckedChange = { darkMode = it }
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, AboutActivity::class.java)
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("About App")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, HelpActivity::class.java)
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Help")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, ContactUsActivity::class.java)
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Contact Us")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, MovieLoginActivity::class.java)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red
            )
        ) {
            Text("Logout")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    MovieReviewApplicationTheme {
        SettingsScreen()
    }
}
