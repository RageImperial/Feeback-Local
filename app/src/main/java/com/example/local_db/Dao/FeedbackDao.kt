package com.example.local_db.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.local_db.Entity.Feedback

@Dao
interface FeedbackDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeedback(feedback: Feedback)

    @Update
    suspend fun updateFeedback(feedback: Feedback)

    @Delete
    suspend fun deleteFeedback(feedback: Feedback)

    @Query("SELECT * FROM feedback WHERE userEmail = :email LIMIT 1")
    suspend fun getFeedbackByUser(email: String): Feedback?

    @Query("SELECT * FROM feedback ORDER BY timestamp DESC")
    fun getAllFeedbacks(): LiveData<List<Feedback>>

    @Query("SELECT * FROM feedback WHERE userEmail = :email")
    fun getOwnFeedbacks(email: String): LiveData<List<Feedback>>
}



