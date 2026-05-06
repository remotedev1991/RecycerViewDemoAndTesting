package com.laddu.recycerviewdemoandtesting

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ComposeTestingBox {

    @get:Rule
    val rule = createComposeRule()


    @Test
    fun testingFirstCompose() {

        rule.setContent {
            Greeting("Android")
        }
        rule.onNodeWithTag("Click Me Button").performClick()

        rule.onNodeWithTag("Simple Text!").assertTextEquals("Hello Button Clicked!!")
    }


    @Test
    fun testingTextFieldAndButtonClick() {

        rule.setContent {
            Greeting("Android")
        }

        rule.onNodeWithTag("Input Field").performTextInput("All")

        rule.onNodeWithTag("Click Me Button").performClick()

        rule.onNodeWithTag("Simple Text!").assertTextEquals("Hello All!")
    }

    @Test
    fun testingListContent() {
        val items = List(200) { "Item ${it + 1}" }

        rule.setContent {
            val colorState = remember { mutableStateOf(Color.White) }

            LazyColumn(modifier = Modifier.testTag("LazyColumn")) {
                items(items) { item ->  //Item 1, Item 2,
                    Text(
                        text = item, modifier = Modifier
                            .background(colorState.value)
                            .clickable {
                                colorState.value = Color.Blue
                            }
                            .testTag(item))
                }
            }
        }

        rule.onNodeWithTag("LazyColumn").performScrollToNode(hasText("Item 80")).assertIsDisplayed()

    }

}