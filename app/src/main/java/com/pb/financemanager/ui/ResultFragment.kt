package com.pb.financemanager.ui

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.pb.financemanager.R
import com.pb.financemanager.logic.FinanceManager
import com.pb.financemanager.model.FinanceModel

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.pb_fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val salary = arguments?.getDouble("salary") ?: 0.0
        val rent   = arguments?.getDouble("rent")   ?: 0.0
        val food   = arguments?.getDouble("food")   ?: 0.0

        val model   = FinanceModel(salary, rent, food)
        val manager = FinanceManager(model)

        val tvResult   = view.findViewById<TextView>(R.id.pb_tv_result)
        val tvIdentity = view.findViewById<TextView>(R.id.pb_tv_identity)

        tvResult.text = manager.getSummary()

        if (manager.isBalancePositive) {
            tvResult.setTextColor(Color.parseColor("#2E7D32"))
        } else {
            tvResult.setTextColor(Color.parseColor("#C62828"))
        }

        tvIdentity.text = "სახელი: Pailak Janamian | დაბადების წელი: 2003"
    }
}
