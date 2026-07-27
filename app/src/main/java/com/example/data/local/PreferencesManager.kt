package com.example.data.local

import android.content.Context
import com.example.util.AppCurrency
import com.example.util.AppLanguage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PreferencesManager(context: Context) {
    private val prefs = context.getSharedPreferences("money_manager_prefs", Context.MODE_PRIVATE)

    private val _currency = MutableStateFlow(getSavedCurrency())
    val currency: StateFlow<AppCurrency> = _currency

    private val _language = MutableStateFlow(getSavedLanguage())
    val language: StateFlow<AppLanguage> = _language

    fun setCurrency(currency: AppCurrency) {
        prefs.edit().putString("currency_code", currency.code).apply()
        _currency.value = currency
    }

    private fun getSavedCurrency(): AppCurrency {
        val code = prefs.getString("currency_code", AppCurrency.MMK.code) ?: AppCurrency.MMK.code
        return AppCurrency.entries.find { it.code == code } ?: AppCurrency.MMK
    }

    fun setLanguage(language: AppLanguage) {
        prefs.edit().putString("language_code", language.code).apply()
        _language.value = language
    }

    private fun getSavedLanguage(): AppLanguage {
        val code = prefs.getString("language_code", AppLanguage.ENGLISH.code) ?: AppLanguage.ENGLISH.code
        return AppLanguage.entries.find { it.code == code } ?: AppLanguage.ENGLISH
    }

    fun isFirstRun(): Boolean {
        return prefs.getBoolean("is_first_run", true)
    }

    fun setFirstRunCompleted() {
        prefs.edit().putBoolean("is_first_run", false).apply()
    }
}
