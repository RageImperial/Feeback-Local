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

class AdminActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FeedbackAdapter
    private lateinit var viewModel: FeedbackViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Create ViewModel using simple factory (no extra params)
        val factory = FeedbackViewModelFactory(application)
        viewModel = ViewModelProvider(this, factory)[FeedbackViewModel::class.java]

        // Current user info for adapter
        val currentUserEmail = "admin@gmail.com"
        val isAdmin = true

        // Adapter with admin privileges
        adapter = FeedbackAdapter(
            mutableListOf(),
            this,
            currentUserEmail = currentUserEmail,
            isAdmin = isAdmin,
            onUpdate = { feedback ->
                viewModel.updateFeedback(feedback)
                Toast.makeText(this, "Feedback updated", Toast.LENGTH_SHORT).show()
            },
            onDelete = { feedback ->
                viewModel.deleteFeedback(feedback)
                Toast.makeText(this, "Feedback deleted", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter

        // Admin sees all feedback
        viewModel.getAllFeedbacks().observe(this) { feedbackList ->
            adapter.setData(feedbackList)
        }

        val btnLogout = findViewById<TextView>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
