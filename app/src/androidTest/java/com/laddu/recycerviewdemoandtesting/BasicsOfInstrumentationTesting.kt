package com.laddu.recycerviewdemoandtesting

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.regex.Pattern.matches

@RunWith(AndroidJUnit4::class)
class BasicsOfInstrumentationTesting {

    @get:Rule
    val rule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testingButtonClick() {

        //AAA - Arrange, Act, Assert

        onView(withId(R.id.button)).perform(click())

        onView(withId(R.id.textView)).check(matches(withText("Button Clicked!")))

        //Matchers - withId, withText, isDisplayed, etc - find the UI elements based on their properties
        //Actions - click, typeText, scrollTo, etc - perform actions on the UI elements
        //Assertions - matches, doesNotMatch, etc - verify the state of the UI after performing actions
    }

    @Test
    fun testingButtonClickAndTextUpdate() {

        onView(withId(R.id.otp_box)).perform(typeText("Hey there!"))

        onView(withId(R.id.button)).perform(click())

        onView(withId(R.id.textView)).check(matches(withTextLength(10)))

    }


    @Test
    fun testingTheComponentsUsingBreakingMethod() {

        val otpBox = onView(withId(R.id.otp_box))

        //ViewInteraction - represents a UI element that we can interact with in our tests.
        // It allows us to perform actions and assertions on that element.

        val unknown = otpBox.perform(typeText("Hello World!"))

        unknown.perform(click())

    }





}