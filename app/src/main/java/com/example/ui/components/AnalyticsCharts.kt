package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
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
import kotlin.math.cos
import kotlin.math.sin

data class CategoryExpenseShare(
    val category: String,
    val amount: Double,
    val percentage: Float,
    val color: Color
)

@Composable
fun IncomeVsExpenseBarChart(
    income: Double,
    expense: Double,
    currency: AppCurrency,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val total = (income + expense).coerceAtLeast(1.0)
    val maxVal = maxOf(income, expense, 1.0)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkCardSurface)
            .border(1.dp, DarkCardBorder, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = Strings.get("incomeVsExpense", language),
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Canvas(modifier = Modifier.fillMaxWidth().height(140.dp)) {
                val width = size.width
                val height = size.height
                val barWidth = width * 0.28f

                val incRatio = (income / maxVal).toFloat().coerceIn(0.05f, 1f)
                val expRatio = (expense / maxVal).toFloat().coerceIn(0.05f, 1f)

                val incHeight = height * incRatio
                val expHeight = height * expRatio

                val incLeft = width * 0.18f
                val expLeft = width * 0.54f

                // Grid line at 50% & 100%
                drawLine(
                    color = DarkCardBorder,
                    start = Offset(0f, 0f),
                    end = Offset(width, 0f),
                    strokeWidth = 2f
                )
                drawLine(
                    color = DarkCardBorder,
                    start = Offset(0f, height / 2f),
                    end = Offset(width, height / 2f),
                    strokeWidth = 1f
                )

                // Income bar
                drawRoundRect(
                    color = IncomeGreen,
                    topLeft = Offset(incLeft, height - incHeight),
                    size = Size(barWidth, incHeight),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f)
                )

                // Expense bar
                drawRoundRect(
                    color = ExpenseRed,
                    topLeft = Offset(expLeft, height - expHeight),
                    size = Size(barWidth, expHeight),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(IncomeGreen, CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(text = Strings.get("income", language), color = TextSecondary, fontSize = 12.sp)
                    Text(text = formatAmount(income, currency), color = IncomeGreen, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(ExpenseRed, CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(text = Strings.get("expense", language), color = TextSecondary, fontSize = 12.sp)
                    Text(text = formatAmount(expense, currency), color = ExpenseRed, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun CategoryPieChart(
    expenseShares: List<CategoryExpenseShare>,
    currency: AppCurrency,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkCardSurface)
            .border(1.dp, DarkCardBorder, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = Strings.get("expenseByCategory", language),
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (expenseShares.isEmpty() || expenseShares.all { it.amount <= 0 }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = Strings.get("noTransactions", language),
                    color = TextSecondary,
                    fontSize = 14.sp
                )
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Donut Chart Canvas
                Canvas(
                    modifier = Modifier
                        .size(140.dp)
                        .padding(8.dp)
                ) {
                    var startAngle = -90f
                    val outerRadius = size.minDimension / 2f
                    val strokeWidth = 32.dp.toPx()

                    expenseShares.forEach { share ->
                        val sweepAngle = (share.percentage / 100f) * 360f
                        if (sweepAngle > 0) {
                            drawArc(
                                color = share.color,
                                startAngle = startAngle,
                                sweepAngle = sweepAngle,
                                useCenter = false,
                                topLeft = Offset(strokeWidth / 2, strokeWidth / 2),
                                size = Size(size.width - strokeWidth, size.height - strokeWidth),
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = strokeWidth)
                            )
                            startAngle += sweepAngle
                        }
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Category Legends
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    expenseShares.take(5).forEach { share ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(share.color, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = share.category,
                                    color = TextPrimary,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1
                                )
                            }
                            Text(
                                text = "${share.percentage.toInt()}%",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
