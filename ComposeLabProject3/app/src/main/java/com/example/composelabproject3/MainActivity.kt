package com.example.composelabproject3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    SingleSelectCheckboxScreen()
                }
            }
        }
    }
}

@Composable
fun SingleSelectCheckboxScreen() {
    var selectedOption by remember { mutableStateOf("None") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Select One")

        Spacer(modifier = Modifier.height(12.dp))

        GenderCheckboxRow(
            label = "Male",
            checked = selectedOption == "Male",
            onCheckedChange = { if (it) selectedOption = "Male" }
        )

        GenderCheckboxRow(
            label = "Female",
            checked = selectedOption == "Female",
            onCheckedChange = { if (it) selectedOption = "Female" }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Selected: $selectedOption")
    }
}

@Composable
fun GenderCheckboxRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    androidx.compose.foundation.layout.Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
        Text(text = label)
    }
}

@Preview(showBackground = true)
@Composable
fun SingleSelectCheckboxPreview() {
    MaterialTheme {
        SingleSelectCheckboxScreen()
    }
}
