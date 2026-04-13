package com.example.assignment2

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.assignment2.R
import com.example.assignment2.data.model.LoginRequest
import com.example.assignment2.ui.login.LoginViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel


class MainActivity : AppCompatActivity() {

    // Inject the LoginViewModel using Koin delegation
    private val viewModel: LoginViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        // Observe the loading state to show/hide the progress bar
        viewModel.isLoading.observe(this) { isLoading ->
            if (isLoading) {
                progressBar.visibility = View.VISIBLE
                btnLogin.isEnabled = false // Prevent multiple clicks
            } else {
                progressBar.visibility = View.GONE
                btnLogin.isEnabled = true
            }
        }

        // Observe the result of the login operation
        viewModel.loginResult.observe(this) { result ->
            result.onSuccess { response ->
                // Show success message
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()

                // Extract the keypass
                val keypass = response.keypass

                // TODO: Navigate to DashboardActivity and pass the 'keypass'
                // Navigate to DashboardActivity and pass the 'keypass'

                val intent = android.content.Intent(this@MainActivity, com.example.assignment2.ui.dashboard.DashboardActivity::class.java)
                intent.putExtra("KEYPASS", keypass)
                startActivity(intent)
                finish()
            }.onFailure { error ->
                // Show error message
                Toast.makeText(this, "Login Failed: ${error.message}", Toast.LENGTH_LONG).show()
            }
        }

        // Set up the click listener for the login button
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Input validation
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both username and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create a request object and trigger the login process in ViewModel
            val request = LoginRequest(username = username, password = password)
            viewModel.performLogin(request)
        }

    }
}