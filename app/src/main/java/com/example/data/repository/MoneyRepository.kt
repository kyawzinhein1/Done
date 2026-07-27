package com.example.data.repository

import com.example.data.local.BudgetDao
import com.example.data.local.CategoryDao
import com.example.data.local.PreferencesManager
import com.example.data.local.TransactionDao
import com.example.data.model.BudgetEntity
import com.example.data.model.CategoryEntity
import com.example.data.model.TransactionEntity
import com.example.util.AppCurrency
import com.example.util.AppLanguage
import com.example.util.DemoData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class MoneyRepository(
    private val transactionDao: TransactionDao,
    private val budgetDao: BudgetDao,
    private val categoryDao: CategoryDao,
    private val prefs: PreferencesManager
) {
    val allTransactions: Flow<List<TransactionEntity>> = transactionDao.getAllTransactions()
    val allBudgets: Flow<List<BudgetEntity>> = budgetDao.getAllBudgets()
    val allCategories: Flow<List<CategoryEntity>> = categoryDao.getAllCategories()

    val currency: StateFlow<AppCurrency> get() = prefs.currency
    val language: StateFlow<AppLanguage> get() = prefs.language

    suspend fun checkAndSeedInitialData() {
        if (prefs.isFirstRun()) {
            categoryDao.insertAll(DemoData.getDefaultCategoryEntities())
            budgetDao.insertAll(DemoData.getDefaultBudgets())
            transactionDao.insertAll(DemoData.getDemoTransactions())
            prefs.setFirstRunCompleted()
        }
    }

    suspend fun loadDemoData() {
        categoryDao.insertAll(DemoData.getDefaultCategoryEntities())
        budgetDao.insertAll(DemoData.getDefaultBudgets())
        transactionDao.insertAll(DemoData.getDemoTransactions())
    }

    suspend fun insertTransaction(transaction: TransactionEntity) {
        transactionDao.insertTransaction(transaction)
    }

    suspend fun deleteTransaction(id: String) {
        transactionDao.deleteTransactionById(id)
    }

    suspend fun setBudget(category: String, limit: Double) {
        budgetDao.insertBudget(BudgetEntity(category = category, monthlyLimit = limit))
    }

    suspend fun deleteBudget(category: String) {
        budgetDao.deleteBudgetByCategory(category)
    }

    suspend fun addCustomCategory(name: String, type: String) {
        val id = "cat-${type.take(3)}-${UUID.randomUUID().toString().take(8)}"
        categoryDao.insertCategory(CategoryEntity(id = id, name = name, type = type, isCustom = true))
    }

    suspend fun deleteCategory(id: String) {
        categoryDao.deleteCategoryById(id)
    }

    suspend fun resetAllData() {
        transactionDao.deleteAll()
        budgetDao.deleteAll()
        categoryDao.deleteAll()
        // re-insert default non-custom categories
        categoryDao.insertAll(DemoData.getDefaultCategoryEntities())
    }

    fun setCurrency(currency: AppCurrency) {
        prefs.setCurrency(currency)
    }

    fun setLanguage(language: AppLanguage) {
        prefs.setLanguage(language)
    }

    suspend fun exportJsonData(transactions: List<TransactionEntity>, budgets: List<BudgetEntity>, categories: List<CategoryEntity>): String {
        val root = JSONObject()
        val txArray = JSONArray()
        transactions.forEach {
            val obj = JSONObject()
            obj.put("id", it.id)
            obj.put("type", it.type)
            obj.put("category", it.category)
            obj.put("amount", it.amount)
            obj.put("date", it.date)
            obj.put("description", it.description)
            txArray.put(obj)
        }
        root.put("transactions", txArray)

        val bgArray = JSONArray()
        budgets.forEach {
            val obj = JSONObject()
            obj.put("category", it.category)
            obj.put("monthlyLimit", it.monthlyLimit)
            bgArray.put(obj)
        }
        root.put("budgets", bgArray)

        val catArray = JSONArray()
        categories.forEach {
            val obj = JSONObject()
            obj.put("id", it.id)
            obj.put("name", it.name)
            obj.put("type", it.type)
            obj.put("isCustom", it.isCustom)
            catArray.put(obj)
        }
        root.put("categories", catArray)

        return root.toString(2)
    }

    suspend fun importJsonData(jsonString: String): Boolean {
        return try {
            val root = JSONObject(jsonString)
            if (root.has("transactions")) {
                val txArray = root.getJSONArray("transactions")
                val txList = mutableListOf<TransactionEntity>()
                for (i in 0 until txArray.length()) {
                    val obj = txArray.getJSONObject(i)
                    txList.add(
                        TransactionEntity(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            type = obj.optString("type", "expense"),
                            category = obj.optString("category", "Others"),
                            amount = obj.optDouble("amount", 0.0),
                            date = obj.optLong("date", System.currentTimeMillis()),
                            description = obj.optString("description", "")
                        )
                    )
                }
                transactionDao.deleteAll()
                transactionDao.insertAll(txList)
            }

            if (root.has("budgets")) {
                val bgArray = root.getJSONArray("budgets")
                val bgList = mutableListOf<BudgetEntity>()
                for (i in 0 until bgArray.length()) {
                    val obj = bgArray.getJSONObject(i)
                    bgList.add(
                        BudgetEntity(
                            category = obj.getString("category"),
                            monthlyLimit = obj.getDouble("monthlyLimit")
                        )
                    )
                }
                budgetDao.deleteAll()
                budgetDao.insertAll(bgList)
            }

            if (root.has("categories")) {
                val catArray = root.getJSONArray("categories")
                val catList = mutableListOf<CategoryEntity>()
                for (i in 0 until catArray.length()) {
                    val obj = catArray.getJSONObject(i)
                    catList.add(
                        CategoryEntity(
                            id = obj.getString("id"),
                            name = obj.getString("name"),
                            type = obj.getString("type"),
                            isCustom = obj.optBoolean("isCustom", false)
                        )
                    )
                }
                categoryDao.deleteAll()
                categoryDao.insertAll(catList)
            }

            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
