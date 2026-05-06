package com.laddu.recycerviewdemoandtesting

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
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

        rule.setContent{
            Greeting("Android")
        }
        rule.onNodeWithTag("Click Me Button").performClick()

        rule.onNodeWithTag("Simple Text!").assertTextEquals("Hello Button Clicked!!")
    }


    @Test
    fun testingTextFieldAndButtonClick() {

        rule.setContent{
            Greeting("Android")
        }

        rule.onNodeWithTag("Input Field").performTextInput("All")

        rule.onNodeWithTag("Click Me Button").performClick()

        rule.onNodeWithTag("Simple Text!").assertTextEquals("Hello All!")
    }

}