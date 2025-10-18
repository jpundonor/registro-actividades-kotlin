package cl.unab.registroactividades.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import cl.unab.registroactividades.R
import cl.unab.registroactividades.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ActivityViewModel by activityViewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(requireContext(), { _,selectedYear, selectedMonth, selectedDay ->
                val dateFormatted = "%02d-%02d-%04d".format(selectedDay, selectedMonth + 1, selectedYear)
                binding.etDate.setText(dateFormatted)
            }, year, month, day).show()
        }

        binding.etTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(requireContext(), { _, selectedHour, selectedMinute ->
                    val timeFormatted = "%02d:%02d".format(selectedHour, selectedMinute)
                    binding.etTime.setText(timeFormatted)
                }, hour, minute, true).show()
        }


        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val date = binding.etDate.text.toString().trim()
            val time = binding.etTime.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()

            if (name.isEmpty() || date.isEmpty() || time.isEmpty()) {
                Toast.makeText(requireContext(), "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addActivity(name, date, time, description)
            Toast.makeText(requireContext(), "Actividad registrada", Toast.LENGTH_SHORT).show()

            // Limpiar campos
            binding.etName.text.clear()
            binding.etDate.text.clear()
            binding.etTime.text.clear()
            binding.etDescription.text.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}