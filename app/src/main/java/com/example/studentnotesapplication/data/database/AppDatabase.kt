package com.example.studentnotesapplication.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.studentnotesapplication.data.entity.Student
import com.example.studentnotesapplication.data.entity.Teacher
import com.example.studentnotesapplication.data.entity.Note
import com.example.studentnotesapplication.data.dao.StudentDao
import com.example.studentnotesapplication.data.dao.TeacherDao
import com.example.studentnotesapplication.data.dao.NoteDao
import com.example.studentnotesapplication.data.converter.StringListConverter

@Database(
    entities = [Student::class, Teacher::class, Note::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(StringListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun studentDao(): StudentDao
    abstract fun teacherDao(): TeacherDao
    abstract fun noteDao(): NoteDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_notes_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
