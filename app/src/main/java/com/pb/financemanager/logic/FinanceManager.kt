package com.pb.financemanager.logic

import com.pb.financemanager.model.FinanceModel

class FinanceManager(private val model: FinanceModel) {

    private val savingsPercent: Double = 8.0

    val totalExpenses: Double
        get() = model.rent + model.food

    val remainingBalance: Double
        get() = model.salary - totalExpenses

    val savingsAmount: Double
        get() = model.salary * (savingsPercent / 100.0)

    val isBalancePositive: Boolean
        get() = model.salary >= totalExpenses

    fun getSummary(): String {
        return buildString {
            appendLine("შემოსავალი: ${formatGel(model.salary)}")
            appendLine("ქირა: ${formatGel(model.rent)}")
            appendLine("კვება: ${formatGel(model.food)}")
            appendLine("ჯამური ხარჯი: ${formatGel(totalExpenses)}")
            appendLine("დანაზოგი (${savingsPercent.toInt()}%): ${formatGel(savingsAmount)}")
            appendLine("ნაშთი: ${formatGel(remainingBalance)}")
        }.trimEnd()
    }

    private fun formatGel(amount: Double): String = "%.2f ₾".format(amount)
}
