package com.laddu.recycerviewdemoandtesting

import android.view.View
import android.widget.TextView
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.TypeSafeMatcher

fun withTextLength(expectedLength: Int): Matcher<View> {

    return object : TypeSafeMatcher<View>() {

        override fun describeTo(description: Description) {
            description.appendText("with text length: $expectedLength")
        }

        override fun matchesSafely(view: View): Boolean {
            if (view !is TextView) return false
            return view.text.length == expectedLength
        }
    }
}