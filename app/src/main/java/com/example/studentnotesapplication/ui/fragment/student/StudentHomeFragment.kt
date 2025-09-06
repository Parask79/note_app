package com.example.studentnotesapplication.ui.fragment.student

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.databinding.FragmentStudentHomeBinding

import com.example.studentnotesapplication.ui.adapter.NotesAdapter
import com.example.studentnotesapplication.ui.viewmodel.NoteViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class StudentHomeFragment : Fragment() {
    
    private var _binding: FragmentStudentHomeBinding? = null
    private val binding get() = _binding!!
    
    private val noteViewModel: NoteViewModel by viewModels()
    private lateinit var notesAdapter: NotesAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupViews()
        observeViewModel()
        
        // TODO: Get student ID from preferences or arguments
        val studentId = 1 // Temporary hardcoded value
        noteViewModel.loadNotesByStudent(studentId)
    }
    
    private fun setupRecyclerView() {
        notesAdapter = NotesAdapter { note ->
            // Navigate to view note
            val action = StudentHomeFragmentDirections.actionStudentHomeFragmentToViewNoteFragment(
                noteId = note.id,
                isTeacherView = false
            )
            findNavController().navigate(action)
        }
        
        binding.rvNotes.apply {
            adapter = notesAdapter
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
        }
    }
    
    private fun setupViews() {
        binding.fabAddNote.setOnClickListener {
            // TODO: Get student ID and teacher ID from preferences or arguments
            val studentId = 1 // Temporary hardcoded value
            val teacherId = 1 // Temporary hardcoded value
            
            val action = StudentHomeFragmentDirections.actionStudentHomeFragmentToAddNoteFragment(
                studentId = studentId,
                teacherId = teacherId
            )
            findNavController().navigate(action)
        }
    }
    
    private fun observeViewModel() {
        noteViewModel.notes.observe(viewLifecycleOwner) { notes ->
            if (notes.isEmpty()) {
                binding.tvEmptyState.visibility = View.VISIBLE
                binding.rvNotes.visibility = View.GONE
            } else {
                binding.tvEmptyState.visibility = View.GONE
                binding.rvNotes.visibility = View.VISIBLE
                notesAdapter.submitList(notes)
            }
        }
        
        noteViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
