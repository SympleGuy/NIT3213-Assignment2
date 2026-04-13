package com.example.assignment2.ui.dashboard

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment2.R
import org.koin.androidx.viewmodel.ext.android.viewModel

// Activity to display the list of dashboard entities
class DashboardActivity : AppCompatActivity(){

    // Inject DashboardViewModel using Koin
    private val viewModel: DashboardViewModel by viewModel()

    private lateinit var adapter: DashboardAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Retrieve the keypass passed from Login screen
        val keypass = intent.getStringExtra("KEYPASS")

        if (keypass == null) {
            Toast.makeText(this, "Authentication error. Missing keypass.", Toast.LENGTH_SHORT).show()
            finish() // Close screen if there is no keypass
            return
        }

        // Initialize UI components
        val rvDashboard = findViewById<RecyclerView>(R.id.rvDashboard)
        val progressBar = findViewById<ProgressBar>(R.id.progressBarDashboard)

        // Setup RecyclerView and Adapter
        adapter = DashboardAdapter(emptyList()) { selectedEntity ->
            // TODO: Implement click event to navigate to Details Screen later
            // Create an Intent to navigate to DetailsActivity and pass all necessary data
            val intent = android.content.Intent(this@DashboardActivity, com.example.assignment2.ui.details.DetailsActivity::class.java).apply {
                putExtra("EXTRA_EVENT", selectedEntity.event)
                putExtra("EXTRA_LOCATION", selectedEntity.location)
                putExtra("EXTRA_KEY_FIGURE", selectedEntity.keyFigure)
                putExtra("EXTRA_START_YEAR", selectedEntity.startYear ?: 0)
                putExtra("EXTRA_END_YEAR", selectedEntity.endYear ?: 0)
                putExtra("EXTRA_DESCRIPTION", selectedEntity.description)
            }
            startActivity(intent) // Execute the transition
        }

        rvDashboard.layoutManager = LinearLayoutManager(this)
        rvDashboard.adapter = adapter

        // Observe loading state
        viewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        // Observe data list and update adapter
        viewModel.dashboardItems.observe(this) { items ->
            adapter.updateData(items)
        }

        // Observe error messages
        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                Toast.makeText(this, "Error: $errorMsg", Toast.LENGTH_LONG).show()
            }
        }

        // Trigger API call using the retrieved keypass
        viewModel.fetchDashboardData(keypass)
    }
}