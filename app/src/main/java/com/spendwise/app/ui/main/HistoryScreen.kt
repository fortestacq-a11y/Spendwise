package com.spendwise.app.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.spendwise.app.navigation.Routes
import com.spendwise.app.ui.theme.*

data class Transaction(val icon: String, val title: String, val time: String, val amount: String, val isExpense: Boolean)

val sampleTransactions = listOf(
    Transaction("🍽️", "Organic Bistro",   "Today • 01:20 PM",   "-₹1,850",  true),
    Transaction("💰", "Golden Hour Bonus", "Yesterday • 06:15 PM","+₹1,200", false),
    Transaction("🛍️", "Linen Soul Wear",  "May 12 • 11:45 AM",  "-₹4,200",  true),
    Transaction("🧘", "Zen Garden Spa",   "May 11 • 03:30 PM",  "-₹2,100",  true),
    Transaction("💼", "Freelance Project", "May 10 • 10:00 AM",  "+₹15,000", false),
)

@Composable
fun HistoryScreen(navController: NavHostController, onEditTransaction: () -> Unit) {
    val filters = listOf("All", "Date", "Type", "Category", "Amount")
    var activeFilter by remember { mutableStateOf("All") }

    Scaffold(containerColor = StoneBase,
        bottomBar = {
            BottomNavBar(current = Routes.HISTORY,
                onHome    = { navController.navigate(Routes.HOME) },
                onHistory = {},
                onAdd     = { navController.navigate(Routes.ADD_TRANSACTION) },
                onExport  = { navController.navigate(Routes.EXPORT) },
                onSettings= { navController.navigate(Routes.SETTINGS) })
        }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            Spacer(Modifier.height(64.dp))
            // Search bar
            Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
                .clip(RoundedCornerShape(16.dp)).background(Color(0xFFEAE6CF))
                .padding(horizontal = 16.dp, vertical = 12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("🔍", style = MaterialTheme.typography.bodyLarge, color = AccentGold.copy(alpha = 0.4f))
                    Text("Search transactions...", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.3f))
                }
            }

            Spacer(Modifier.height(16.dp))

            // Filter chips
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                filters.forEach { filter ->
                    FilterChipItem(text = filter, active = filter == activeFilter, onClick = { activeFilter = filter })
                }
            }

            Spacer(Modifier.height(16.dp))

            Text("RECENT TRANSACTIONS", style = MaterialTheme.typography.labelSmall,
                color = AccentGold.copy(alpha = 0.6f), modifier = Modifier.padding(horizontal = 32.dp))
            Spacer(Modifier.height(8.dp))

            LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(sampleTransactions) { tx ->
                    TransactionRow(tx = tx, onClick = onEditTransaction)
                }
            }
        }
    }
}

@Composable
private fun FilterChipItem(text: String, active: Boolean, onClick: () -> Unit) {
    val bg = if (active) Color(0xFFDDD9C2) else StoneBase
    Box(modifier = Modifier.clip(RoundedCornerShape(50.dp)).background(bg)
        .clickable { onClick() }.padding(horizontal = 20.dp, vertical = 10.dp)) {
        Text(text, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = if (active) ZenText else ZenText.copy(alpha = 0.6f))
    }
}

@Composable
fun TransactionRow(tx: Transaction, onClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
        .background(StoneBase).clickable { onClick() }.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFFEAE6CF)),
                    contentAlignment = Alignment.Center) { Text(tx.icon) }
                Column {
                    Text(tx.title, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = ZenText)
                    Text(tx.time, style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f))
                }
            }
            Text(tx.amount, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = if (tx.isExpense) ZenRed else ZenGreen)
        }
    }
}
