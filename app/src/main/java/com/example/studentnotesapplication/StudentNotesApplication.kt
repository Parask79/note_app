package com.example.studentnotesapplication

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class StudentNotesApplication : Application() {
    
    @Inject
    lateinit var databaseInitializer: com.example.studentnotesapplication.data.util.DatabaseInitializer
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize database with sample data
        CoroutineScope(Dispatchers.IO).launch {
            try {
                databaseInitializer.initializeDatabase()
            } catch (e: Exception) {
                // Handle initialization error
                e.printStackTrace()
            }
        }
    }
}
