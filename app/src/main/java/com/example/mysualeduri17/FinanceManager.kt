package com.example.mysualeduri17

class FinanceManager {
    // Replace 7 (length of last name = Zaridze) and 5 (birth month = march)
    private val savingsPercent: Double = 7.0 + 5.0

    fun calculateTotalExpenses(data: FinanceModel): Double {
        return data.rent + data.food
    }

    fun calculateTotalSavings(data: FinanceModel): Double {
        val expenses = calculateTotalExpenses(data)
        return (data.salary - expenses) * (savingsPercent / 100.0)
    }
}