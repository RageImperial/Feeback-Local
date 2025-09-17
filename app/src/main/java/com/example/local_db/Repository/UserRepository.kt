package com.example.local_db.Repository

import com.example.local_db.Dao.UserDao
import com.example.local_db.Entity.User

class UserRepository(private val userDao: UserDao) {

    suspend fun register(user: User) = userDao.registerUser(user)
    suspend fun login(name: String, password: String): User? = userDao.loginUser(name, password)
    suspend fun getUser(username: String) = userDao.getUser(username)

}
