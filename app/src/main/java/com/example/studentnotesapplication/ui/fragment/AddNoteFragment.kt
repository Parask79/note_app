package com.example.studentnotesapplication.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.notesapp.databinding.FragmentAddNoteBinding
import com.example.studentnotesapplication.data.entity.Note

import com.example.studentnotesapplication.ui.viewmodel.NoteViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddNoteFragment : Fragment() {
    
    private var _binding: FragmentAddNoteBinding? = null
    private val binding get() = _binding!!
    
    private val noteViewModel: NoteViewModel by viewModels()
    private val args: AddNoteFragmentArgs by navArgs()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddNoteBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViews()
        observeViewModel()
    }
    
    private fun setupViews() {
        binding.btnSaveNote.setOnClickListener {
            saveNote()
        }
        
        binding.btnCamera.setOnClickListener {
            // TODO: Implement camera functionality
            Toast.makeText(context, "Camera feature coming soon", Toast.LENGTH_SHORT).show()
        }
        
        binding.btnGallery.setOnClickListener {
            // TODO: Implement gallery functionality
            Toast.makeText(context, "Gallery feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun saveNote() {
        val title = binding.etNoteTitle.text.toString().trim()
        val description = binding.etNoteDescription.text.toString().trim()
        
        if (title.isEmpty() || description.isEmpty()) {
            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }
        
        val note = Note(
            title = title,
            description = description,
            teacherId = args.teacherId,
            studentId = args.studentId,
            imageUrls = emptyList() // TODO: Add image URLs when implemented
        )
        
        noteViewModel.addNote(note)
    }
    
    private fun observeViewModel() {
        noteViewModel.operationResult.observe(viewLifecycleOwner) { result ->
            when (result) {
                is NoteViewModel.OperationResult.Success -> {
                    Toast.makeText(context, result.message, Toast.LENGTH_SHORT).show()
                    findNavController().navigateUp()
                }
                is NoteViewModel.OperationResult.Error -> {
                    Toast.makeText(context, result.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
        
        noteViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnSaveNote.isEnabled = !isLoading
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
