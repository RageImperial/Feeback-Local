package com.example.local_db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.local_db.Dao.FeedbackDao
import com.example.local_db.Dao.UserDao
import com.example.local_db.Entity.Feedback
import com.example.local_db.Entity.User

@Database(entities = [User::class, Feedback::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun feedbackDao(): FeedbackDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "feedback_app_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
