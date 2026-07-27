package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.TransactionEntity
import com.example.ui.components.AddEditTransactionDialog
import com.example.ui.components.ExportImportDialog
import com.example.ui.components.ManageCategoriesDialog
import com.example.ui.components.SetBudgetDialog
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.BudgetScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TransactionsScreen
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkCardBorder
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.PrimaryIndigo
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.MoneyViewModel
import com.example.util.Strings

data class NavTabItem(
    val titleKey: String,
    val icon: ImageVector
)

@Composable
fun MoneyApp(
    viewModel: MoneyViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableIntStateOf(0) }

    // Dialog States
    var showAddTransactionDialog by remember { mutableStateOf(false) }
    var transactionToEdit by remember { mutableStateOf<TransactionEntity?>(null) }
    var initialAddType by remember { mutableStateOf("expense") }

    var showSetBudgetDialog by remember { mutableStateOf(false) }
    var budgetToEditCategory by remember { mutableStateOf<String?>(null) }
    var budgetToEditLimit by remember { mutableStateOf<Double?>(null) }

    var showManageCategoriesDialog by remember { mutableStateOf(false) }

    var showExportImportDialog by remember { mutableStateOf(false) }
    var exportImportMode by remember { mutableStateOf("export") }
    var exportJsonString by remember { mutableStateOf("") }

    val tabs = listOf(
        NavTabItem("navDashboard", Icons.Default.Home),
        NavTabItem("navTransactions", Icons.Default.ReceiptLong),
        NavTabItem("navBudgets", Icons.Default.PieChart),
        NavTabItem("navAnalytics", Icons.Default.BarChart),
        NavTabItem("navSettings", Icons.Default.Settings)
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = DarkCardSurface,
                contentColor = TextPrimary,
                tonalElevation = 8.dp
            ) {
                tabs.forEachIndexed { index, tab ->
                    val selected = selectedTab == index
                    NavigationBarItem(
                        selected = selected,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = Strings.get(tab.titleKey, uiState.language)
                            )
                        },
                        label = {
                            Text(
                                text = Strings.get(tab.titleKey, uiState.language),
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = TextPrimary,
                            selectedTextColor = PrimaryIndigo,
                            indicatorColor = PrimaryIndigo,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        },
        containerColor = DarkBackground,
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> DashboardScreen(
                    state = uiState,
                    onQuickAdd = { type ->
                        initialAddType = type
                        transactionToEdit = null
                        showAddTransactionDialog = true
                    },
                    onViewAllTransactions = { selectedTab = 1 },
                    onTransactionClick = { tx ->
                        transactionToEdit = tx
                        showAddTransactionDialog = true
                    }
                )
                1 -> TransactionsScreen(
                    state = uiState,
                    onAddTransaction = {
                        initialAddType = "expense"
                        transactionToEdit = null
                        showAddTransactionDialog = true
                    },
                    onTransactionClick = { tx ->
                        transactionToEdit = tx
                        showAddTransactionDialog = true
                    }
                )
                2 -> BudgetScreen(
                    state = uiState,
                    onSetBudgetClick = {
                        budgetToEditCategory = null
                        budgetToEditLimit = null
                        showSetBudgetDialog = true
                    },
                    onCategoryBudgetClick = { cat, limit ->
                        budgetToEditCategory = cat
                        budgetToEditLimit = limit
                        showSetBudgetDialog = true
                    }
                )
                3 -> AnalyticsScreen(
                    state = uiState
                )
                4 -> SettingsScreen(
                    state = uiState,
                    onSelectCurrency = { viewModel.setCurrency(it) },
                    onSelectLanguage = { viewModel.setLanguage(it) },
                    onManageCategoriesClick = { showManageCategoriesDialog = true },
                    onExportBackupClick = {
                        viewModel.exportBackupJson { json ->
                            exportJsonString = json
                            exportImportMode = "export"
                            showExportImportDialog = true
                        }
                    },
                    onImportBackupClick = {
                        exportImportMode = "import"
                        showExportImportDialog = true
                    },
                    onLoadDemoDataClick = { viewModel.loadDemoData() },
                    onResetAllDataClick = { viewModel.resetAllData() }
                )
            }
        }
    }

    // Add / Edit Transaction Dialog
    if (showAddTransactionDialog) {
        AddEditTransactionDialog(
            transactionToEdit = transactionToEdit,
            initialType = initialAddType,
            incomeCategories = uiState.incomeCategories,
            expenseCategories = uiState.expenseCategories,
            language = uiState.language,
            onDismiss = { showAddTransactionDialog = false },
            onSave = { type, category, amount, date, description ->
                if (transactionToEdit == null) {
                    viewModel.addTransaction(type, category, amount, date, description)
                } else {
                    viewModel.updateTransaction(transactionToEdit!!.id, type, category, amount, date, description)
                }
                showAddTransactionDialog = false
            },
            onDelete = {
                transactionToEdit?.let { viewModel.deleteTransaction(it.id) }
                showAddTransactionDialog = false
            }
        )
    }

    // Set Budget Dialog
    if (showSetBudgetDialog) {
        SetBudgetDialog(
            initialCategory = budgetToEditCategory,
            initialLimit = budgetToEditLimit,
            expenseCategories = uiState.expenseCategories,
            language = uiState.language,
            onDismiss = { showSetBudgetDialog = false },
            onSave = { category, limit ->
                viewModel.setBudget(category, limit)
                showSetBudgetDialog = false
            }
        )
    }

    // Manage Categories Dialog
    if (showManageCategoriesDialog) {
        ManageCategoriesDialog(
            categories = uiState.categories,
            language = uiState.language,
            onDismiss = { showManageCategoriesDialog = false },
            onAddCategory = { name, type -> viewModel.addCustomCategory(name, type) },
            onDeleteCategory = { id -> viewModel.deleteCategory(id) }
        )
    }

    // Export / Import Dialog
    if (showExportImportDialog) {
        ExportImportDialog(
            mode = exportImportMode,
            jsonString = exportJsonString,
            language = uiState.language,
            onDismiss = { showExportImportDialog = false },
            onImportJson = { json ->
                viewModel.importBackupJson(json) { success ->
                    if (success) {
                        showExportImportDialog = false
                    }
                }
            }
        )
    }
}
