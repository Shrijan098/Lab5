package com.example.composelabproject4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RadioColorScreen()
                }
            }
        }
    }
}

@Composable
fun RadioColorScreen() {
    var selectedColorName by remember { mutableStateOf("Red") }
    var backgroundColor by remember { mutableStateOf(Color.Red.copy(alpha = 0.2f)) }

    val options = listOf("Red", "Green", "Yellow", "Gray")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Choose a color")

        Spacer(modifier = Modifier.height(12.dp))

        options.forEach { option ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedColorName == option,
                    onClick = { selectedColorName = option }
                )
                Text(text = option)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            backgroundColor = when (selectedColorName) {
                "Red" -> Color.Red.copy(alpha = 0.25f)
                "Green" -> Color.Green.copy(alpha = 0.25f)
                "Yellow" -> Color.Yellow.copy(alpha = 0.35f)
                else -> Color.Gray.copy(alpha = 0.3f)
            }
        }) {
            Text("Change Background Color")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RadioColorPreview() {
    MaterialTheme {
        RadioColorScreen()
    }
}
