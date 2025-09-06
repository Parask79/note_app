package com.example.studentnotesapplication.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.databinding.FragmentTeacherListBinding

import com.example.studentnotesapplication.ui.adapter.TeachersAdapter
import com.example.studentnotesapplication.ui.viewmodel.TeacherListViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TeacherListFragment : Fragment() {
    
    private var _binding: FragmentTeacherListBinding? = null
    private val binding get() = _binding!!
    
    private val teacherListViewModel: TeacherListViewModel by viewModels()
    private lateinit var teachersAdapter: TeachersAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeacherListBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
        
        teacherListViewModel.loadTeachers()
    }
    
    private fun setupRecyclerView() {
        teachersAdapter = TeachersAdapter()
        
        binding.rvTeachers.apply {
            adapter = teachersAdapter
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
        }
    }
    
    private fun observeViewModel() {
        teacherListViewModel.teachers.observe(viewLifecycleOwner) { teachers ->
            if (teachers.isEmpty()) {
                binding.tvEmptyState.visibility = View.VISIBLE
                binding.rvTeachers.visibility = View.GONE
            } else {
                binding.tvEmptyState.visibility = View.GONE
                binding.rvTeachers.visibility = View.VISIBLE
                teachersAdapter.submitList(teachers)
            }
        }
        
        teacherListViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        teacherListViewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                binding.tvError.text = it
                binding.tvError.visibility = View.VISIBLE
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
