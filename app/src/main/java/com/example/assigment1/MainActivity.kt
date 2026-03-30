package com.example.assigment1

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import android.widget.EditText
import android.widget.Button

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//Variables and UI elements
        val btnSuggest = findViewById<Button>(R.id.btnSuggest)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val edtTime = findViewById<EditText>(R.id.edtTime)
        val txtResults = findViewById<TextView>(R.id.txtResults)

        //When the button is clicked a suggestion will be given depending on the users time of day
        btnSuggest.setOnClickListener {
            val timeOfDay = edtTime.text.toString()

            if (timeOfDay == "Morning") {
                txtResults.text = "Send a text to a loved one saying 'Good Morning'"
            } else if (timeOfDay == "Afternoon") {
                txtResults.text = "Send a text 'Lets go get something to eat'"
            } else if (timeOfDay == "Night") {
                txtResults.text = "Send a text 'Goodnight'"
            } else if (timeOfDay == "Mid-Morning") {
                txtResults.text =
                    "Send a text to friend to ask if they want to hang out after class ends"
            } else if (timeOfDay == "Afternoon-Snack") {
                txtResults.text =
                    "Send a text to your girlfriend or boyfriend if they want something to eat"
            } else if (timeOfDay == "Dinner") {
                txtResults.text = "Call your best friend to check up on them"
            } else
                txtResults.text =
                    "Incorrect input"     //If the user enters the wrong time of day an error will be shown


            //Reset the TextView
            btnReset.setOnClickListener {
                edtTime.text.clear()
                txtResults.text = ""
            }













            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}