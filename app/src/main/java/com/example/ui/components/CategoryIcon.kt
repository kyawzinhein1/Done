package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Redeem
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ExpenseRed
import com.example.ui.theme.IncomeGreen
import com.example.ui.theme.PrimaryIndigo

@Composable
fun CategoryIcon(
    category: String,
    type: String,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp
) {
    val (icon, color) = getCategoryIconAndColor(category, type)
    Box(
        modifier = modifier
            .size(size)
            .background(color.copy(alpha = 0.18f), shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = category,
            tint = color,
            modifier = Modifier.padding(size * 0.22f)
        )
    }
}

fun getCategoryIconAndColor(category: String, type: String): Pair<ImageVector, Color> {
    return when (category.lowercase()) {
        "food", "grocery", "restaurant" -> Pair(Icons.Default.Fastfood, Color(0xFFF59E0B))
        "transportation", "fuel", "taxi" -> Pair(Icons.Default.DirectionsCar, Color(0xFF3B82F6))
        "shopping" -> Pair(Icons.Default.ShoppingBag, Color(0xFFEC4899))
        "housing", "rent" -> Pair(Icons.Default.Home, Color(0xFF8B5CF6))
        "utilities", "electricity", "internet" -> Pair(Icons.Default.Lightbulb, Color(0xFF10B981))
        "entertainment" -> Pair(Icons.Default.Movie, Color(0xFF6366F1))
        "healthcare", "medical" -> Pair(Icons.Default.LocalHospital, Color(0xFFEF4444))
        "education" -> Pair(Icons.Default.School, Color(0xFF14B8A6))

        "salary" -> Pair(Icons.Default.AttachMoney, IncomeGreen)
        "freelance" -> Pair(Icons.Default.Work, Color(0xFF06B6D4))
        "investment" -> Pair(Icons.Default.TrendingUp, Color(0xFF10B981))
        "gift" -> Pair(Icons.Default.Redeem, Color(0xFFF43F5E))

        else -> if (type == "income") Pair(Icons.Default.TrendingUp, IncomeGreen) else Pair(Icons.Default.Category, ExpenseRed)
    }
}
