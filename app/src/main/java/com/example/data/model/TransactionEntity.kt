package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String,
    val type: String, // "income" or "expense"
    val category: String,
    val amount: Double,
    val date: Long, // timestamp in millis
    val description: String
)
