package com.example.studentnotesapplication.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.notesapp.R

import com.example.studentnotesapplication.ui.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : Fragment() {
    
    private val authViewModel: AuthViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Check authentication status after a short delay
        CoroutineScope(Dispatchers.Main).launch {
            delay(2000) // Show splash for 2 seconds
            checkAuthStatus()
        }
    }
    
    private fun checkAuthStatus() {
        authViewModel.checkAuthStatus()
        authViewModel.authState.observe(viewLifecycleOwner) { authState ->
            when (authState) {
                is AuthViewModel.AuthState.Success -> {
                    when (authState.userType) {
                        "student" -> {
       //                     findNavController().navigate(R.id.action_splashFragment_to_studentHomeFragment)
                        }
                        "teacher" -> {
        //                    findNavController().navigate(R.id.action_splashFragment_to_teacherHomeFragment)
                        }
                    }
                }
                is AuthViewModel.AuthState.LoggedOut -> {
          //          findNavController().navigate(R.id.action_splashFragment_to_loginFragment)
                }
                else -> {
                    // Handle error state
          //          findNavController().navigate(R.id.action_splashFragment_to_loginFragment)
                }
            }
        }
    }
}
