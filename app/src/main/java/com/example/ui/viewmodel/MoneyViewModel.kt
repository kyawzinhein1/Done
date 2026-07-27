package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.MoneyDatabase
import com.example.data.local.PreferencesManager
import com.example.data.model.TransactionEntity
import com.example.data.repository.MoneyRepository
import com.example.util.AppCurrency
import com.example.util.AppLanguage
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class MoneyViewModel(application: Application) : AndroidViewModel(application) {
    private val db = MoneyDatabase.getInstance(application)
    private val prefs = PreferencesManager(application)
    private val repository = MoneyRepository(
        transactionDao = db.transactionDao(),
        budgetDao = db.budgetDao(),
        categoryDao = db.categoryDao(),
        prefs = prefs
    )

    init {
        viewModelScope.launch {
            repository.checkAndSeedInitialData()
        }
    }

    val uiState: StateFlow<MoneyUiState> = combine(
        repository.allTransactions,
        repository.allBudgets,
        repository.allCategories,
        repository.currency,
        repository.language
    ) { txs, budgets, cats, curr, lang ->
        MoneyUiState(
            transactions = txs,
            budgets = budgets,
            categories = cats,
            currency = curr,
            language = lang,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MoneyUiState(isLoading = true)
    )

    fun addTransaction(type: String, category: String, amount: Double, date: Long, description: String) {
        viewModelScope.launch {
            val tx = TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = type,
                category = category,
                amount = amount,
                date = date,
                description = description
            )
            repository.insertTransaction(tx)
        }
    }

    fun updateTransaction(id: String, type: String, category: String, amount: Double, date: Long, description: String) {
        viewModelScope.launch {
            val tx = TransactionEntity(
                id = id,
                type = type,
                category = category,
                amount = amount,
                date = date,
                description = description
            )
            repository.insertTransaction(tx)
        }
    }

    fun deleteTransaction(id: String) {
        viewModelScope.launch {
            repository.deleteTransaction(id)
        }
    }

    fun setBudget(category: String, limit: Double) {
        viewModelScope.launch {
            repository.setBudget(category, limit)
        }
    }

    fun deleteBudget(category: String) {
        viewModelScope.launch {
            repository.deleteBudget(category)
        }
    }

    fun addCustomCategory(name: String, type: String) {
        viewModelScope.launch {
            repository.addCustomCategory(name, type)
        }
    }

    fun deleteCategory(id: String) {
        viewModelScope.launch {
            repository.deleteCategory(id)
        }
    }

    fun setCurrency(currency: AppCurrency) {
        repository.setCurrency(currency)
    }

    fun setLanguage(language: AppLanguage) {
        repository.setLanguage(language)
    }

    fun loadDemoData() {
        viewModelScope.launch {
            repository.loadDemoData()
        }
    }

    fun resetAllData() {
        viewModelScope.launch {
            repository.resetAllData()
        }
    }

    fun exportBackupJson(onResult: (String) -> Unit) {
        viewModelScope.launch {
            val state = uiState.value
            val json = repository.exportJsonData(state.transactions, state.budgets, state.categories)
            onResult(json)
        }
    }

    fun importBackupJson(jsonString: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val success = repository.importJsonData(jsonString)
            onResult(success)
        }
    }
}
