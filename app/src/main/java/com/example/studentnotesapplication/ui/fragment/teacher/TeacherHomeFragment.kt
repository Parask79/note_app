package com.example.studentnotesapplication.ui.fragment.teacher

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.databinding.FragmentTeacherHomeBinding

import com.example.studentnotesapplication.ui.adapter.NotesAdapter
import com.example.studentnotesapplication.ui.viewmodel.NoteViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TeacherHomeFragment : Fragment() {
    
    private var _binding: FragmentTeacherHomeBinding? = null
    private val binding get() = _binding!!
    
    private val noteViewModel: NoteViewModel by viewModels()
    private lateinit var notesAdapter: NotesAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeacherHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
        
        // TODO: Get teacher ID from preferences or arguments
        val teacherId = 1 // Temporary hardcoded value
        noteViewModel.loadNotesForTeacher(teacherId)
    }
    
    private fun setupRecyclerView() {
        notesAdapter = NotesAdapter { note ->
            // Navigate to view note with teacher view mode
            val action = TeacherHomeFragmentDirections.actionTeacherHomeFragmentToViewNoteFragment(
                noteId = note.id,
                isTeacherView = true
            )
            findNavController().navigate(action)
        }
        
        binding.rvNotes.apply {
            adapter = notesAdapter
            layoutManager = LinearLayoutManager(context)
            setHasFixedSize(true)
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
