package com.example.composelabproject2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TextFieldButtonImageScreen()
                }
            }
        }
    }
}

@Composable
fun TextFieldButtonImageScreen() {
    var inputText by remember { mutableStateOf("") }
    var buttonClicked by remember { mutableStateOf(false) }
    var topMessage by remember { mutableStateOf("Enter digits and press the button") }
    var imageToggle by remember { mutableStateOf(false) }

    val imageRes = if (imageToggle) R.drawable.sample_image_b else R.drawable.sample_image_a

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = topMessage)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Numeric Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Entered text: $inputText",
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = {
                buttonClicked = !buttonClicked
                imageToggle = !imageToggle
                topMessage = if (buttonClicked) {
                    "Button clicked. Image changed."
                } else {
                    "Button reset. Tap again to toggle image."
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (buttonClicked) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary
            )
        ) {
            Text(if (buttonClicked) "Clicked" else "Click Me")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Toggled image",
            modifier = Modifier.size(140.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextFieldButtonImagePreview() {
    MaterialTheme {
        TextFieldButtonImageScreen()
    }
}
