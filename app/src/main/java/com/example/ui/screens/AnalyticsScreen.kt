package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CategoryExpenseShare
import com.example.ui.components.CategoryIcon
import com.example.ui.components.CategoryPieChart
import com.example.ui.components.IncomeVsExpenseBarChart
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.TextPrimary
import com.example.ui.viewmodel.MoneyUiState
import com.example.util.Strings

private val ChartColors = listOf(
    Color(0xFFF59E0B),
    Color(0xFF3B82F6),
    Color(0xFFEC4899),
    Color(0xFF8B5CF6),
    Color(0xFF10B981),
    Color(0xFF6366F1),
    Color(0xFFEF4444),
    Color(0xFF14B8A6),
    Color(0xFFF43F5E)
)

@Composable
fun AnalyticsScreen(
    state: MoneyUiState,
    modifier: Modifier = Modifier
) {
    val lang = state.language
    val curr = state.currency

    val expenseTxs = state.transactions.filter { it.type == "expense" }
    val totalExpense = expenseTxs.sumOf { it.amount }

    val categoryGroup = expenseTxs.groupBy { it.category }
        .mapValues { entry -> entry.value.sumOf { it.amount } }
        .toList()
        .sortedByDescending { it.second }

    val expenseShares = categoryGroup.mapIndexed { index, pair ->
        val cat = pair.first
        val amt = pair.second
        val pct = if (totalExpense > 0) ((amt / totalExpense) * 100).toFloat() else 0f
        val color = ChartColors[index % ChartColors.size]
        CategoryExpenseShare(category = cat, amount = amt, percentage = pct, color = color)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }

        item {
            Text(
                text = Strings.get("navAnalytics", lang),
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Income vs Expense Comparison Bar Chart
        item {
            IncomeVsExpenseBarChart(
                income = state.totalIncome,
                expense = state.totalExpense,
                currency = curr,
                language = lang
            )
        }

        // Category Expense Distribution Pie Chart
        item {
            CategoryPieChart(
                expenseShares = expenseShares,
                currency = curr,
                language = lang
            )
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
