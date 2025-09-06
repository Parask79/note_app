package com.example.studentnotesapplication.di

import android.content.Context
import com.example.studentnotesapplication.data.database.AppDatabase
import com.example.studentnotesapplication.data.dao.StudentDao
import com.example.studentnotesapplication.data.dao.TeacherDao
import com.example.studentnotesapplication.data.dao.NoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }
    
    @Provides
    fun provideStudentDao(database: AppDatabase): StudentDao {
        return database.studentDao()
    }
    
    @Provides
    fun provideTeacherDao(database: AppDatabase): TeacherDao {
        return database.teacherDao()
    }
    
    @Provides
    fun provideNoteDao(database: AppDatabase): NoteDao {
        return database.noteDao()
    }
}
