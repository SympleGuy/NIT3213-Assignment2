package com.example.assignment2.ui.details

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.assignment2.R

// Activity to display the full details of a selected historical event
class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        // Retrieve data passed from DashboardActivity via Intent
        val event = intent.getStringExtra("EXTRA_EVENT") ?: "Unknown Event"
        val location = intent.getStringExtra("EXTRA_LOCATION") ?: "Unknown Location"
        val keyFigure = intent.getStringExtra("EXTRA_KEY_FIGURE") ?: "Unknown Figure"
        val startYear = intent.getIntExtra("EXTRA_START_YEAR", 0)
        val endYear = intent.getIntExtra("EXTRA_END_YEAR", 0)
        val description = intent.getStringExtra("EXTRA_DESCRIPTION") ?: "No description available."

        // Find UI components
        val tvEvent = findViewById<TextView>(R.id.tvDetailEvent)
        val tvKeyFigure = findViewById<TextView>(R.id.tvDetailKeyFigure)
        val tvLocation = findViewById<TextView>(R.id.tvDetailLocation)
        val tvYears = findViewById<TextView>(R.id.tvDetailYears)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)

        // Find the Back button
        val btnBack = findViewById<ImageButton>(R.id.btnBackIcon)
        // Set click listener to the button
        btnBack.setOnClickListener {
            finish()
        }
        // Bind data to the UI
        tvEvent.text = event
        tvKeyFigure.text = "Key Figure: $keyFigure"
        tvLocation.text = "Location: $location"
        tvYears.text = "Timeline: $startYear - $endYear"
        tvDescription.text = description
    }
}