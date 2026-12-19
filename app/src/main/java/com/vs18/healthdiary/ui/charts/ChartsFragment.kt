package com.vs18.healthdiary.ui.charts

import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.*
import androidx.lifecycle.lifecycleScope
import com.vs18.healthdiary.viewmodel.HealthViewModel
import com.vs18.healthdiary.databinding.FragmentChartsBinding
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.utils.ColorTemplate
import kotlinx.coroutines.launch
import java.time.LocalDate

class ChartsFragment : Fragment() {

    private var _binding: FragmentChartsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HealthViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentChartsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val end = LocalDate.now().toEpochDay()
        val start = end - 89

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.getEntriesInRange(start, end).collect { entries ->
                if (entries.isEmpty()) {
                    binding.textNoData.visibility = View.VISIBLE
                    return@collect
                }

                binding.textNoData.visibility = View.GONE

                val sleepEntries = entries.mapIndexed { index, entry ->
                    Entry(index.toFloat(), entry.sleepHours)
                }
                setupChart(binding.chartSleep, sleepEntries, "Сон (години)", ColorTemplate.MATERIAL_COLORS[0])

                val moodEntries = entries.mapIndexed { index, entry ->
                    Entry(index.toFloat(), entry.mood.toFloat())
                }
                setupChart(binding.chartMood, moodEntries, "Настрій", ColorTemplate.MATERIAL_COLORS[1])

                val stepEntries = entries.mapIndexed { index, entry ->
                    Entry(index.toFloat(), entry.steps.toFloat())
                }
                setupChart(binding.chartSteps, stepEntries, "Кроки", ColorTemplate.MATERIAL_COLORS[2])

                val weightEntries = entries.mapIndexedNotNull { index, entry ->
                    entry.weight?.let { Entry(index.toFloat(), it) }
                }
                setupChart(binding.chartWeight, weightEntries, "Вага (кг)", ColorTemplate.MATERIAL_COLORS[3])
            }
        }
    }

    private fun setupChart(
        chart: com.github.mikephil.charting.charts.LineChart,
        data: List<Entry>,
        label: String,
        color: Int
    ) {
        val dataSet = LineDataSet(data, label).apply {
            this.color = color
            valueTextColor = Color.BLACK
            valueTextSize = 12f
            lineWidth = 3.5f
            setCircleColor(color)
            circleRadius = 5f
            setDrawCircleHole(false)
            mode = LineDataSet.Mode.CUBIC_BEZIER
            cubicIntensity = 0.2f
        }

        chart.apply {
            this.data = LineData(dataSet)
            description.isEnabled = false
            legend.isEnabled = true
            xAxis.isEnabled = false
            axisRight.isEnabled = false
            axisLeft.axisMinimum = 0f
            setTouchEnabled(true)
            isDragEnabled = true
            setScaleEnabled(true)
            setPinchZoom(true)
            setBackgroundColor(Color.WHITE)
            animateX(800)
            invalidate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}