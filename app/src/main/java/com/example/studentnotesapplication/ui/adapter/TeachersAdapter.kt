package com.example.studentnotesapplication.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.notesapp.databinding.ItemTeacherBinding
import com.example.studentnotesapplication.data.api.TeacherApiModel


class TeachersAdapter : ListAdapter<TeacherApiModel, TeachersAdapter.TeacherViewHolder>(TeacherDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeacherViewHolder {
        val binding = ItemTeacherBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TeacherViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: TeacherViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    class TeacherViewHolder(
        private val binding: ItemTeacherBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(teacher: TeacherApiModel) {
            binding.apply {
                tvTeacherName.text = "${teacher.firstName} ${teacher.lastName}"
                tvTeacherEmail.text = teacher.email
                
                // Load teacher avatar using Glide
                Glide.with(ivTeacherAvatar.context)
                    .load(teacher.avatar)
                    .placeholder(android.R.drawable.ic_menu_myplaces)
                    .error(android.R.drawable.ic_menu_myplaces)
                    .circleCrop()
                    .into(ivTeacherAvatar)
            }
        }
    }
    
    private class TeacherDiffCallback : DiffUtil.ItemCallback<TeacherApiModel>() {
        override fun areItemsTheSame(oldItem: TeacherApiModel, newItem: TeacherApiModel): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: TeacherApiModel, newItem: TeacherApiModel): Boolean {
            return oldItem == newItem
        }
    }
}
