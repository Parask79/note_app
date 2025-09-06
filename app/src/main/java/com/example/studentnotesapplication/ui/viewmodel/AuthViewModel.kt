package com.example.studentnotesapplication.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentnotesapplication.data.entity.Student
import com.example.studentnotesapplication.data.entity.Teacher
import com.example.studentnotesapplication.data.preferences.UserPreferences
import com.example.studentnotesapplication.data.repository.StudentRepository
import com.example.studentnotesapplication.data.repository.TeacherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val studentRepository: StudentRepository,
    private val teacherRepository: TeacherRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {
    
    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    fun login(email: String, password: String, userType: String) {
        if (email.isBlank() || password.isBlank()) {
            _authState.value = AuthState.Error("Please fill in all fields")
            return
        }
        
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val user = when (userType) {
                    "student" -> studentRepository.authenticateStudent(email, password)
                    "teacher" -> teacherRepository.authenticateTeacher(email, password)
                    else -> null
                }
                
                if (user != null) {
                    val userId = when (user) {
                        is Student -> user.id
                        is Teacher -> user.id
                        else -> 0
                    }
                    
                    userPreferences.saveUserSession(userId, userType, email)
                    _authState.value = AuthState.Success(userType, userId)
                } else {
                    _authState.value = AuthState.Error("Invalid credentials")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error("Login failed: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            userPreferences.clearUserSession()
            _authState.value = AuthState.LoggedOut
        }
    }
    
    fun checkAuthStatus() {
        viewModelScope.launch {
            val isLoggedIn = userPreferences.isLoggedIn.first()
            if (isLoggedIn) {
                val userType = userPreferences.userType.first()
                val userId = userPreferences.userId.first()
                if (userType != null && userId != null) {
                    _authState.value = AuthState.Success(userType, userId)
                } else {
                    _authState.value = AuthState.LoggedOut
                }
            } else {
                _authState.value = AuthState.LoggedOut
            }
        }
    }
    
    sealed class AuthState {
        object LoggedOut : AuthState()
        data class Success(val userType: String, val userId: Int) : AuthState()
        data class Error(val message: String) : AuthState()
    }
}
