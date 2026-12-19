package com.vs18.healthdiary.ui.home

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.viewpager.*
import androidx.recyclerview.widget.*
import com.vs18.healthdiary.data.entity.HealthEntry
import com.vs18.healthdiary.databinding.ItemHealthBinding
import java.time.LocalDate
import java.time.format.*
import java.util.*

class HealthAdapter(
    private val onEdit: (HealthEntry) -> Unit,
    private val onDelete: (HealthEntry) -> Unit
) : ListAdapter<HealthEntry, HealthAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(private val binding: ItemHealthBinding) : RecyclerView.ViewHolder(binding.root) {
        @SuppressLint("SetTextI18n")
        fun bind(entry: HealthEntry, onEdit: (HealthEntry) -> Unit, onDelete: (HealthEntry) -> Unit) {
            val date = LocalDate.ofEpochDay(entry.date)
            val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale("uk"))
            binding.textDate.text = date.format(formatter)
            binding.textDayOfWeek.text = date.dayOfWeek.getDisplayName(TextStyle.FULL, Locale("uk"))

            binding.textSleep.text = "${entry.sleepHours} год"
            binding.textMood.text = "Настрій: ${entry.mood}/5"
            binding.textSteps.text = "${entry.steps} кроків"
            binding.textWeight.text = entry.weight?.let { "$it кг" } ?: "-"

            binding.buttonEdit.setOnClickListener { onEdit(entry) }
            binding.buttonDelete.setOnClickListener { onDelete(entry)  }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHealthBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), onEdit, onDelete)
    }

    class DiffCallback : DiffUtil.ItemCallback<HealthEntry>() {
        override fun areItemsTheSame(oldItem: HealthEntry, newItem: HealthEntry) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: HealthEntry, newItem: HealthEntry) = oldItem == newItem
    }
}