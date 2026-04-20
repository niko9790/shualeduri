package com.example.mysualeduri17
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mysualeduri17.databinding.FragmentBBinding

class FragmentB : Fragment() {

    private var _binding: FragmentBBinding? = null
    private val binding get() = _binding!!
    private val financeManager = FinanceManager()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set identity programmatically
        binding.nzTextIdentity.text = "Student: Nikoloz Zaridze\nYear of Birth: 2006"

        // Retrieve data from Bundle
        val salary = arguments?.getDouble("SALARY") ?: 0.0
        val rent = arguments?.getDouble("RENT") ?: 0.0
        val food = arguments?.getDouble("FOOD") ?: 0.0

        // Perform Calculations
        val model = FinanceModel(salary, rent, food)
        val totalExpenses = financeManager.calculateTotalExpenses(model)
        val totalSavings = financeManager.calculateTotalSavings(model)

        // Apply Visual Validation
        if (totalExpenses > salary) {
            binding.nzTextResult.setTextColor(Color.RED)
            binding.nzTextResult.text = "Warning: Expenses exceed salary!\n\nTotal Expenses: $$totalExpenses"
        } else {
            binding.nzTextResult.setTextColor(Color.parseColor("#4CAF50")) // Green color
            binding.nzTextResult.text = "Finances are healthy!\n\nTotal Expenses: $$totalExpenses\nSavings calculated: $$totalSavings"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}