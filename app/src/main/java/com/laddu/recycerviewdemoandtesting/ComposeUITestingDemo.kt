package com.laddu.recycerviewdemoandtesting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.laddu.recycerviewdemoandtesting.ui.theme.RecycerViewDemoAndTestingTheme

class ComposeUITestingDemo : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecycerViewDemoAndTestingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TestingDynamicColorChange(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TestingDynamicColorChange(modifier: Modifier = Modifier) {
    val items = List(200) { "Item ${it + 1}" }
    val colorStateList = remember {
        mutableStateListOf(
            *Array(items.size) {
                Color.Gray
            }
        )
    }


    val selectedTextList = remember {
        mutableStateListOf(*Array(items.size) { "" })
    }


    LazyColumn(
        modifier = modifier
            .testTag("LazyColumn")
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items.size) { index ->  //Item 1, Item 2,
            val item = items[index]
            Text(
                text = "$item \t\t\t ${selectedTextList[index]}", modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = colorStateList[index],
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(16.dp)
                    .clickable {
                        selectedTextList[index] = "Selected"
                        colorStateList[index] = Color(
                            red = (0..255).random(),
                            green = (0..255).random(),
                            blue = (0..255).random(),
                        )
                    }
                    .testTag(item)
            )
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    val textInput = remember { mutableStateOf(name) }
    val input = remember { mutableStateOf("") }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Hello ${textInput.value}!",
                modifier = Modifier.testTag("Simple Text!")
            )

            Spacer(modifier.height(10.dp))

            OutlinedTextField(
                value = input.value,
                onValueChange = { input.value = it },
                modifier = Modifier.testTag("Input Field")
            )

            Spacer(modifier.height(10.dp))

            Button(onClick = {
                textInput.value = input.value
            }, modifier = Modifier.testTag("Click Me Button")) {
                Text(text = "Click Me")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RecycerViewDemoAndTestingTheme {
        Greeting("Android")
    }
}