package com.laddu.recycerviewdemoandtesting

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.auth.api.phone.SmsRetriever

class MainActivity : AppCompatActivity() {


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val button = findViewById<Button>(R.id.button)
        val textView = findViewById<TextView>(R.id.textView)
        val textBox = findViewById<EditText>(R.id.otp_box)
        var inputString = ""
        textBox.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(p0: Editable?) {
                inputString = p0.toString()
            }

            override fun beforeTextChanged(
                p0: CharSequence?,
                p1: Int,
                p2: Int,
                p3: Int
            ) {

            }

            override fun onTextChanged(
                p0: CharSequence?,
                p1: Int,
                p2: Int,
                p3: Int
            ) {

            }
        })

        button.setOnClickListener {
            textView.text = inputString
        }
    }

    private val TAG = "MainActivity"
    val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            Log.d(TAG, "onReceive: Received broadcast: ${intent?.action}")
            // Handle the received broadcast
            if (intent?.action == SmsRetriever.SMS_RETRIEVED_ACTION) {
                val message = intent.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE)
                val otp = Regex("\\d{6}").find(message ?: "")?.value
                findViewById<EditText>(R.id.otp_box).setText(otp)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        registerReceiver(
            receiver,
            IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION),
            RECEIVER_EXPORTED
        )
    }

}