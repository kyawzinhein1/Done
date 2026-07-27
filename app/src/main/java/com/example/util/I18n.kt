package com.example.util

import java.text.NumberFormat
import java.util.Locale

enum class AppLanguage(val code: String, val label: String) {
    ENGLISH("en", "English"),
    MYANMAR("my", "မြန်မာ")
}

enum class AppCurrency(val code: String, val symbol: String, val label: String) {
    MMK("MMK", "Ks", "MMK (Ks)"),
    USD("USD", "$", "USD ($)"),
    EUR("EUR", "€", "EUR (€)"),
    THB("THB", "฿", "THB (฿)"),
    SGD("SGD", "S$", "SGD (S$)"),
    GBP("GBP", "£", "GBP (£)"),
    JPY("JPY", "¥", "JPY (¥)"),
    CNY("CNY", "¥", "CNY (¥)")
}

fun formatAmount(amount: Double, currency: AppCurrency): String {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    val isZeroFraction = currency == AppCurrency.MMK || currency == AppCurrency.JPY
    formatter.maximumFractionDigits = if (isZeroFraction) 0 else 2
    formatter.minimumFractionDigits = if (isZeroFraction) 0 else 2
    val formattedNumber = formatter.format(amount)
    
    return when (currency) {
        AppCurrency.MMK -> "$formattedNumber Ks"
        AppCurrency.USD -> "$$formattedNumber"
        AppCurrency.EUR -> "€$formattedNumber"
        AppCurrency.THB -> "฿$formattedNumber"
        AppCurrency.SGD -> "S$$formattedNumber"
        AppCurrency.GBP -> "£$formattedNumber"
        AppCurrency.JPY -> "¥$formattedNumber"
        AppCurrency.CNY -> "¥$formattedNumber"
    }
}

object Strings {
    fun get(key: String, lang: AppLanguage): String {
        val isMy = lang == AppLanguage.MYANMAR
        return when (key) {
            "appName" -> if (isMy) "Money Manager" else "Money Manager"
            "navDashboard" -> if (isMy) "ပင်မ" else "Home"
            "navTransactions" -> if (isMy) "မှတ်တမ်း" else "Records"
            "navBudgets" -> if (isMy) "ဘတ်ဂျက်" else "Budget"
            "navAnalytics" -> if (isMy) "သုံးသပ်" else "Stats"
            "navSettings" -> if (isMy) "ဆက်တင်" else "Settings"

            "totalBalance" -> if (isMy) "စုစုပေါင်း လက်ကျန်" else "Total Balance"
            "monthlyIncome" -> if (isMy) "လစဉ် ဝင်ငွေ" else "Monthly Income"
            "monthlyExpense" -> if (isMy) "လစဉ် ထွက်ငွေ" else "Monthly Expense"
            "quickAdd" -> if (isMy) "မှတ်တမ်းအသစ်" else "Quick Add"
            "addIncome" -> if (isMy) "+ ဝင်ငွေ" else "+ Income"
            "addExpense" -> if (isMy) "+ ထွက်ငွေ" else "+ Expense"
            "recentTransactions" -> if (isMy) "လတ်တလော မှတ်တမ်းများ" else "Recent Transactions"
            "viewAll" -> if (isMy) "အားလုံးကြည့်ရန်" else "View All"
            "activeBudgetSignals" -> if (isMy) "ဘတ်ဂျက် အခြေအနေများ" else "Active Budget Signals"

            "searchPlaceholder" -> if (isMy) "မှတ်တမ်းများ ရှာဖွေရန်..." else "Search transactions..."
            "allTypes" -> if (isMy) "အားလုံး" else "All"
            "income" -> if (isMy) "ဝင်ငွေ" else "Income"
            "expense" -> if (isMy) "ထွက်ငွေ" else "Expense"
            "noTransactions" -> if (isMy) "မှတ်တမ်း မရှိသေးပါ" else "No transaction logs found."
            "addTransaction" -> if (isMy) "မှတ်တမ်း ထည့်မည်" else "Add Transaction"
            "editTransaction" -> if (isMy) "မှတ်တမ်း ပြင်ဆင်မည်" else "Edit Transaction"
            "deleteTransaction" -> if (isMy) "မှတ်တမ်း ဖျက်မည်" else "Delete Transaction"
            "amount" -> if (isMy) "ပမာဏ" else "Amount"
            "category" -> if (isMy) "အမျိုးအစား" else "Category"
            "date" -> if (isMy) "ရက်စွဲ" else "Date"
            "description" -> if (isMy) "အကြောင်းအရာ" else "Description"
            "save" -> if (isMy) "သိမ်းမည်" else "Save"
            "cancel" -> if (isMy) "မလုပ်တော့ပါ" else "Cancel"
            "delete" -> if (isMy) "ဖျက်မည်" else "Delete"

            "totalBudget" -> if (isMy) "စုစုပေါင်း ဘတ်ဂျက်" else "Total Monthly Budget"
            "spent" -> if (isMy) "သုံးစွဲပြီး" else "Spent"
            "remaining" -> if (isMy) "ကျန်ရှိ" else "Remaining"
            "limit" -> if (isMy) "ကန့်သတ်ချက်" else "Limit"
            "setBudget" -> if (isMy) "ဘတ်ဂျက် သတ်မှတ်မည်" else "Set Budget Limit"
            "noBudgetsSet" -> if (isMy) "ဘတ်ဂျက် ကန့်သတ်ချက် သတ်မှတ်မထားပါ" else "No budget limits configured."
            "safe" -> if (isMy) "ပုံမှန်" else "Safe"
            "warning" -> if (isMy) "သတိပေး" else "Warning"
            "exceeded" -> if (isMy) "ကျော်လွန်" else "Exceeded"

            "incomeVsExpense" -> if (isMy) "ဝင်ငွေနှင့် ထွက်ငွေ နှိုင်းယှဉ်ချက်" else "Income vs Expense"
            "expenseByCategory" -> if (isMy) "ထွက်ငွေ အမျိုးအစားအလိုက် ခွဲခြားမှု" else "Expense Distribution"
            "spendingTrends" -> if (isMy) "ရက်ပေါင်း ၃၀ သုံးစွဲမှု အလားအလာ" else "30-Day Spending Trend"

            "currency" -> if (isMy) "ငွေကြေး ပုံစံ" else "Currency"
            "language" -> if (isMy) "ဘာသာစကား" else "Language"
            "manageCategories" -> if (isMy) "အမျိုးအစားများ စီမံရန်" else "Manage Categories"
            "exportBackup" -> if (isMy) "ဒေတာ ထုတ်ယူမည် (Backup)" else "Export Backup File"
            "importBackup" -> if (isMy) "ဒေတာ ပြန်လည်သွင်းယူမည်" else "Import Backup File"
            "loadDemoData" -> if (isMy) "နမူနာ ဒေတာများ ထည့်မည်" else "Load Demo Data"
            "resetData" -> if (isMy) "ဒေတာ အားလုံး ရှင်းလင်းမည်" else "Reset All Data"
            "confirmResetTitle" -> if (isMy) "ဒေတာ ရှင်းလင်းရန် သေချာပါသလား?" else "Reset All Data?"
            "confirmResetMessage" -> if (isMy) "မှတ်တမ်း၊ ဘတ်ဂျက် နှင့် အမျိုးအစား ဒေတာများ အားလုံး ဖျက်ပစ်ပါမည်။" else "This will delete all transactions, custom categories, and budget limits."

            else -> key
        }
    }
}
