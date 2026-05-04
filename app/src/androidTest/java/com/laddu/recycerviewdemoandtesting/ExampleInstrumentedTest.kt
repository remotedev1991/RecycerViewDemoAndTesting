package com.laddu.recycerviewdemoandtesting

import android.app.Activity
import android.content.Intent
import android.util.Log
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Root
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.android.gms.auth.api.phone.SmsRetriever
import org.hamcrest.TypeSafeMatcher
import org.hamcrest.Description

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val rule = ActivityScenarioRule(MainActivity::class.java)


    @Test
    fun otp_is_received_auto_filled_and_verified() {
        val otp = "123456"
        val intent = Intent(SmsRetriever.SMS_RETRIEVED_ACTION).apply {
            putExtra(SmsRetriever.EXTRA_SMS_MESSAGE, "Your OTP is: $otp")
        }
        InstrumentationRegistry.getInstrumentation().targetContext.sendBroadcast(intent)

        onView(withId(R.id.otp_box)).check(matches(withText(otp)))
    }

}





