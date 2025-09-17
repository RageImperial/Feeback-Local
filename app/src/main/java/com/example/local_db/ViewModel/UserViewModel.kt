package com.example.local_db.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.local_db.AppDatabase
import com.example.local_db.Entity.User
import com.example.local_db.Repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val repository = UserRepository(userDao)

    fun registerUser(user: User) = viewModelScope.launch {
        repository.register(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return repository.login(email, password)
    }

    suspend fun fetchUser(username: String): User? {
        return repository.getUser(username)
    }
}
