package com.pb.financemanager.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.core.os.bundleOf
import com.pb.financemanager.R

class InputFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.pb_fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editSalary = view.findViewById<EditText>(R.id.pb_edit_salary)
        val editRent   = view.findViewById<EditText>(R.id.pb_edit_rent)
        val editFood   = view.findViewById<EditText>(R.id.pb_edit_food)
        val btnCalc    = view.findViewById<Button>(R.id.pb_btn_calculate)

        btnCalc.setOnClickListener {
            val salaryText = editSalary.text.toString().trim()
            val rentText   = editRent.text.toString().trim()
            val foodText   = editFood.text.toString().trim()

            if (salaryText.isEmpty() || rentText.isEmpty() || foodText.isEmpty()) {
                Toast.makeText(requireContext(), "გთხოვთ შეავსოთ ყველა ველი!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val salary = salaryText.toDoubleOrNull()
            val rent   = rentText.toDoubleOrNull()
            val food   = foodText.toDoubleOrNull()

            if (salary == null || rent == null || food == null) {
                Toast.makeText(requireContext(), "შეიყვანეთ სწორი რიცხვები!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bundle = bundleOf(
                "salary" to salary,
                "rent"   to rent,
                "food"   to food
            )

            parentFragmentManager.setFragmentResult("finance_data", bundle)

            val resultFragment = ResultFragment()
            resultFragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.pb_fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }
    }
}
