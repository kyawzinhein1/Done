package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.ExpenseRed
import com.example.ui.theme.IncomeGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.util.AppCurrency
import com.example.util.AppLanguage
import com.example.util.Strings
import com.example.util.formatAmount

@Composable
fun BudgetProgressCard(
    category: String,
    spentAmount: Double,
    limitAmount: Double,
    currency: AppCurrency,
    language: AppLanguage,
    onEditBudget: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = if (limitAmount > 0) (spentAmount / limitAmount).coerceIn(0.0, 1.0).toFloat() else 0f
    val percentInt = if (limitAmount > 0) ((spentAmount / limitAmount) * 100).toInt() else 0

    val (statusText, statusColor) = when {
        percentInt < 70 -> Pair(Strings.get("safe", language), IncomeGreen)
        percentInt <= 100 -> Pair(Strings.get("warning", language), Color(0xFFF59E0B))
        else -> Pair(Strings.get("exceeded", language), ExpenseRed)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(DarkCardSurface)
            .border(1.dp, DarkCardBorder, RoundedCornerShape(14.dp))
            .clickable { onEditBudget() }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CategoryIcon(category = category, type = "expense", size = 36.dp)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = category,
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(statusColor.copy(alpha = 0.2f))
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "$statusText ($percentInt%)",
                    color = statusColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = statusColor,
            trackColor = DarkCardBorder
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${Strings.get("spent", language)}: ${formatAmount(spentAmount, currency)}",
                color = TextSecondary,
                fontSize = 13.sp
            )
            Text(
                text = "${Strings.get("limit", language)}: ${formatAmount(limitAmount, currency)}",
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
