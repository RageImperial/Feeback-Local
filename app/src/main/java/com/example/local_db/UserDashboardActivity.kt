package com.example.local_db

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.local_db.Adpater.FeedbackAdapter
import com.example.local_db.ViewModel.FeedbackViewModel
import com.example.local_db.ViewModel.FeedbackViewModelFactory

class UserDashboardActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FeedbackAdapter
    private lateinit var viewModel: FeedbackViewModel

    private var userEmail: String? = null
    private var username: String? = null
    private var isAdmin: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_user_dashboard)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        username = intent.getStringExtra("name")
        userEmail = intent.getStringExtra("email")
        isAdmin = intent.getBooleanExtra("isAdmin", false)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Create ViewModel using factory (simple application factory)
        val factory = FeedbackViewModelFactory(application)
        viewModel = ViewModelProvider(this, factory)[FeedbackViewModel::class.java]

        // Adapter with current user info
        adapter = FeedbackAdapter(
            mutableListOf(),
            this,
            currentUserEmail = userEmail ?: "",
            isAdmin = isAdmin,
            onUpdate = { feedback -> viewModel.updateFeedback(feedback) },
            onDelete = { feedback -> viewModel.deleteFeedback(feedback) }
        )

        recyclerView.adapter = adapter

        // Load feedback
        if (isAdmin) {
            // Admin sees all feedback
            viewModel.getAllFeedbacks().observe(this) { feedbackList ->
                adapter.setData(feedbackList)
            }
        } else {
            // Normal user sees only their feedback
            userEmail?.let { email ->
                viewModel.getOwnFeedbacks(email).observe(this) { feedbackList ->
                    adapter.setData(feedbackList)
                }
            }
        }

        val btnLogout = findViewById<TextView>(R.id.btnBack)
        btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
