package com.example.local_db.Repository

import androidx.lifecycle.LiveData
import com.example.local_db.Dao.FeedbackDao
import com.example.local_db.Entity.Feedback

class FeedbackRepository(private val feedbackDao: FeedbackDao) {

    suspend fun addFeedback(feedback: Feedback) {
        feedbackDao.insertFeedback(feedback)
    }

    suspend fun updateFeedback(feedback: Feedback) {
        feedbackDao.updateFeedback(feedback)
    }

    suspend fun deleteFeedback(feedback: Feedback) {
        feedbackDao.deleteFeedback(feedback)
    }

    suspend fun getFeedbackByUser(email: String): Feedback? {
        return feedbackDao.getFeedbackByUser(email)
    }

    fun getAllFeedbacks(): LiveData<List<Feedback>> = feedbackDao.getAllFeedbacks()

    fun getOwnFeedbacks(email: String): LiveData<List<Feedback>> = feedbackDao.getOwnFeedbacks(email)
}
