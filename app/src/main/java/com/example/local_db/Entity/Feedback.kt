package com.example.local_db.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "feedback")
data class Feedback(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userEmail: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)