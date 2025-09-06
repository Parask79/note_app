package com.example.studentnotesapplication.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentnotesapplication.data.api.TeacherApiModel
import com.example.studentnotesapplication.data.repository.ApiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeacherListViewModel @Inject constructor(
    private val apiRepository: ApiRepository
) : ViewModel() {
    
    private val _teachers = MutableLiveData<List<TeacherApiModel>>()
    val teachers: LiveData<List<TeacherApiModel>> = _teachers
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    fun loadTeachers(page: Int = 1) {
        _isLoading.value = true
        _error.value = null
        
        viewModelScope.launch {
            try {
                val result = apiRepository.getTeachers(page)
                result.fold(
                    onSuccess = { teachersList ->
                        _teachers.value = teachersList
                        _isLoading.value = false
                    },
                    onFailure = { exception ->
                        _error.value = "Failed to load teachers: ${exception.message}"
                        _isLoading.value = false
                    }
                )
            } catch (e: Exception) {
                _error.value = "Failed to load teachers: ${e.message}"
                _isLoading.value = false
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}
