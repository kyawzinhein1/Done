package com.example.ui.viewmodel

import com.example.data.model.BudgetEntity
import com.example.data.model.CategoryEntity
import com.example.data.model.TransactionEntity
import com.example.util.AppCurrency
import com.example.util.AppLanguage

data class MoneyUiState(
    val transactions: List<TransactionEntity> = emptyList(),
    val budgets: List<BudgetEntity> = emptyList(),
    val categories: List<CategoryEntity> = emptyList(),
    val currency: AppCurrency = AppCurrency.MMK,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val isLoading: Boolean = false
) {
    val totalIncome: Double
        get() = transactions.filter { it.type == "income" }.sumOf { it.amount }

    val totalExpense: Double
        get() = transactions.filter { it.type == "expense" }.sumOf { it.amount }

    val netBalance: Double
        get() = totalIncome - totalExpense

    val incomeCategories: List<String>
        get() = categories.filter { it.type == "income" }.map { it.name }.distinct()

    val expenseCategories: List<String>
        get() = categories.filter { it.type == "expense" }.map { it.name }.distinct()
}
