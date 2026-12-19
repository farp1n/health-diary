package com.vs18.healthdiary.ui.settings

import android.os.*
import androidx.fragment.app.*
import android.view.*
import android.widget.Toast
import com.vs18.healthdiary.viewmodel.HealthViewModel
import com.vs18.healthdiary.databinding.FragmentSettingsBinding
import kotlinx.coroutines.*
import java.io.File
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HealthViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.buttonExport.setOnClickListener {
            exportToCsv()
        }
    }

    private fun exportToCsv() {
        CoroutineScope(Dispatchers.IO).launch {
            viewModel.allEntries.value.let { entries ->
                if (entries.isEmpty()) return@let

                val sb = StringBuilder()
                sb.append("Дата,Сон (год),Настрій,Кроки,Вага (кг)\n")

                entries.sortedBy { it.date }.forEach { entry ->
                    val date = LocalDate.ofEpochDay(entry.date).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                    val weight = entry.weight ?: ""
                    sb.append("$date,${entry.sleepHours},${entry.mood},${entry.steps},$weight\n")
                }

                val file = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Щоденник_здоровя_${System.currentTimeMillis()}.csv")
                file.writeText(sb.toString(), Charsets.UTF_8)

                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(requireContext(), "Експортовано в Downloads", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}