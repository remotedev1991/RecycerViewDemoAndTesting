package com.laddu.recycerviewdemoandtesting

import android.graphics.drawable.ColorDrawable
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.TypeSafeMatcher
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RecyclerViewTesting {

    @get:Rule
    val rule = ActivityScenarioRule(ListActivity::class.java)

    @Test
    fun recyclerView_isDisplayed() {
        onView(withId(R.id.recyclerView)).check(matches(isDisplayed()))
    }

    @Test
    fun recyclerView_scrollsToItem() {
        //at position 50, item is containing text "Item 51"
        onView(withId(R.id.recyclerView)).perform(
            RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(
                50
            )
        )
    }

    @Test
    fun recyclerView_scrollsToItemAndMatchBackgroundColor() {
        //at position 50, item is containing text "Item 51"
        onView(withId(R.id.recyclerView)).perform(
            RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(
                50
            )
        ).check(matches(atPosition(50, withBackgroundColor(android.R.color.holo_blue_light))))
    }

    @Test
    fun recyclerView_scrollsToItemAndMatchTextLength() {
        //at position 50, item is containing text "Item 51"
        onView(withId(R.id.recyclerView)).perform(
            RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(
                50
            )
        ).check(matches(atPosition(50, withBackgroundColor(android.R.color.holo_blue_light))))
    }

    @Test
    fun recyclerView_clickOnItem() {
        onView(withId(R.id.recyclerView)).perform(
            RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(
                30,
                click()
            )
        )
    }

    fun atPosition(position: Int, itemMatcher: Matcher<View>): Matcher<View> {
        return object : TypeSafeMatcher<View>() {

            override fun matchesSafely(p0: View?): Boolean {
                val recyclerView = p0?.rootView?.findViewById<RecyclerView>(R.id.recyclerView)
                val viewHolder = recyclerView?.findViewHolderForAdapterPosition(position)
                return itemMatcher.matches(viewHolder?.itemView)
            }

            override fun describeTo(p0: Description?) {}
        }
    }

    fun withBackgroundColor(color: Int): Matcher<View> {

        return object : TypeSafeMatcher<View>() {

            //this needs to be checked
            // p0 is the view that we are matching against,
            // in this case it will be the itemView of the viewHolder at position 50

            override fun matchesSafely(itemView: View?): Boolean {
                val background = itemView?.background ?: return false
                if (background is ColorDrawable) {
                    val expectedColor = ContextCompat.getColor(itemView.context, color)
                    return background.color == expectedColor
                }
                return false
            }

            override fun describeTo(p0: Description?) {}
        }

    }

}