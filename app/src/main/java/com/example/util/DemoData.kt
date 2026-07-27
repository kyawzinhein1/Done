package com.example.util

import com.example.data.model.BudgetEntity
import com.example.data.model.CategoryEntity
import com.example.data.model.TransactionEntity
import java.util.UUID

object DemoData {
    val defaultIncomeCategories = listOf("Salary", "Freelance", "Investment", "Gift", "Others")
    val defaultExpenseCategories = listOf(
        "Food", "Transportation", "Shopping", "Entertainment",
        "Housing", "Utilities", "Healthcare", "Education", "Others"
    )

    fun getDefaultCategoryEntities(): List<CategoryEntity> {
        val list = mutableListOf<CategoryEntity>()
        defaultIncomeCategories.forEach {
            list.add(CategoryEntity(id = "cat-inc-${it.lowercase()}", name = it, type = "income", isCustom = false))
        }
        defaultExpenseCategories.forEach {
            list.add(CategoryEntity(id = "cat-exp-${it.lowercase()}", name = it, type = "expense", isCustom = false))
        }
        return list
    }

    fun getDefaultBudgets(): List<BudgetEntity> {
        return listOf(
            BudgetEntity(category = "Food", monthlyLimit = 250000.0),
            BudgetEntity(category = "Transportation", monthlyLimit = 100000.0),
            BudgetEntity(category = "Shopping", monthlyLimit = 300000.0),
            BudgetEntity(category = "Entertainment", monthlyLimit = 80000.0),
            BudgetEntity(category = "Housing", monthlyLimit = 450000.0),
            BudgetEntity(category = "Utilities", monthlyLimit = 150000.0),
            BudgetEntity(category = "Healthcare", monthlyLimit = 100000.0),
            BudgetEntity(category = "Education", monthlyLimit = 100000.0)
        )
    }

    fun getDemoTransactions(): List<TransactionEntity> {
        val now = System.currentTimeMillis()
        val dayMillis = 24 * 60 * 60 * 1000L

        return listOf(
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "income",
                category = "Salary",
                amount = 1500000.0,
                date = now - 15 * dayMillis,
                description = "Monthly Salary Payment"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "income",
                category = "Freelance",
                amount = 450000.0,
                date = now - 6 * dayMillis,
                description = "Web Development Project Milestone"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "income",
                category = "Investment",
                amount = 80000.0,
                date = now - 3 * dayMillis,
                description = "Stock Dividends"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Housing",
                amount = 400000.0,
                date = now - 15 * dayMillis,
                description = "Apartment Monthly Rent"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Utilities",
                amount = 85000.0,
                date = now - 10 * dayMillis,
                description = "Electricity Bill"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Utilities",
                amount = 39000.0,
                date = now - 11 * dayMillis,
                description = "Fiber Internet Plan"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Food",
                amount = 75000.0,
                date = now - 14 * dayMillis,
                description = "Weekly Grocery Shopping"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Food",
                amount = 15000.0,
                date = now - 7 * dayMillis,
                description = "Cafe Coffee & Dessert"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Food",
                amount = 85000.0,
                date = now - 4 * dayMillis,
                description = "Family Restaurant Dinner"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Transportation",
                amount = 12000.0,
                date = now - 12 * dayMillis,
                description = "Taxi Ride"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Transportation",
                amount = 35000.0,
                date = now - 5 * dayMillis,
                description = "Fuel Refill"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Shopping",
                amount = 120000.0,
                date = now - 8 * dayMillis,
                description = "New Running Sneakers"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Shopping",
                amount = 180000.0,
                date = now - 7 * dayMillis,
                description = "Ergonomic Office Chair"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Entertainment",
                amount = 18000.0,
                date = now - 3 * dayMillis,
                description = "Movie Tickets & Popcorn"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Entertainment",
                amount = 14000.0,
                date = now - 13 * dayMillis,
                description = "Music Streaming Renewal"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Healthcare",
                amount = 22000.0,
                date = now - 1 * dayMillis,
                description = "Vitamins & Supplements"
            ),
            TransactionEntity(
                id = UUID.randomUUID().toString(),
                type = "expense",
                category = "Education",
                amount = 65000.0,
                date = now - 14 * dayMillis,
                description = "Online Course Subscription"
            )
        )
    }
}
