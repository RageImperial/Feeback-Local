package com.example.local_db.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.local_db.AppDatabase
import com.example.local_db.Entity.Feedback
import com.example.local_db.Repository.FeedbackRepository
import kotlinx.coroutines.launch

class FeedbackViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).feedbackDao()
    private val repo = FeedbackRepository(dao)

    fun addFeedback(feedback: Feedback) = viewModelScope.launch { repo.addFeedback(feedback) }

    fun updateFeedback(feedback: Feedback) = viewModelScope.launch { repo.updateFeedback(feedback) }

    fun deleteFeedback(feedback: Feedback) = viewModelScope.launch { repo.deleteFeedback(feedback) }

    fun getAllFeedbacks(): LiveData<List<Feedback>> = repo.getAllFeedbacks()

    fun getOwnFeedbacks(email: String): LiveData<List<Feedback>> = repo.getOwnFeedbacks(email)

    suspend fun getFeedbackByUser(email: String): Feedback? = repo.getFeedbackByUser(email)
}
