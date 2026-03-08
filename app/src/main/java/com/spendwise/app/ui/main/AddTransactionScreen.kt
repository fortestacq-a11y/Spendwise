package com.spendwise.app.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.spendwise.app.ui.theme.*

@Composable
fun AddTransactionScreen(onBack: () -> Unit) {
    var amount by remember { mutableStateOf("0") }
    var isExpense by remember { mutableStateOf(true) }
    var recipient by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("Oct 24, 2023") }

    Column(modifier = Modifier.fillMaxSize().background(StoneBase)
        .verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(64.dp))

        // Amount display card
        Box(modifier = Modifier.fillMaxWidth().padding(16.dp)
            .clip(RoundedCornerShape(40.dp)).background(Color(0xFFEFEBD5))
            .padding(vertical = 40.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("AMOUNT", style = MaterialTheme.typography.labelSmall,
                    color = AccentGold.copy(alpha = 0.6f), letterSpacing = 3.sp)
                Spacer(Modifier.height(8.dp))
                Text("₹$amount", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 56.sp),
                    color = ZenText, fontWeight = FontWeight.Bold)
            }
        }

        // Income / Expense toggle
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ToggleButton(text = "Income", selected = !isExpense, onClick = { isExpense = false },
                modifier = Modifier.weight(1f))
            ToggleButton(text = "Expense", selected = isExpense, onClick = { isExpense = true },
                modifier = Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))

        // Form fields
        TransactionField(icon = "👤", label = "SENDER/RECIPIENT",
            value = recipient, onValueChange = { recipient = it }, placeholder = "Who is it for?")
        Spacer(Modifier.height(16.dp))
        TransactionField(icon = "📝", label = "REASON/DESCRIPTION",
            value = reason, onValueChange = { reason = it }, placeholder = "What's this for?")
        Spacer(Modifier.height(16.dp))
        TransactionField(icon = "📅", label = "DATE",
            value = date, onValueChange = { date = it }, placeholder = "Select date")

        Spacer(Modifier.height(32.dp))

        // Submit button
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(24.dp)).background(StoneBase)
            .padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
            Text("ADD EXPENSE", style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.ExtraBold, letterSpacing = 3.sp), color = AccentGold)
        }
        Spacer(Modifier.height(80.dp))
    }
}

@Composable
private fun ToggleButton(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    val bg = if (selected) Color(0xFFEAE6CF) else StoneBase
    Box(modifier = modifier.clip(RoundedCornerShape(20.dp)).background(bg).padding(vertical = 16.dp),
        contentAlignment = Alignment.Center) {
        Text(text.uppercase(), style = MaterialTheme.typography.bodySmall.copy(
            fontWeight = FontWeight.Bold, letterSpacing = 2.sp), color = ZenText)
    }
}

@Composable
private fun TransactionField(icon: String, label: String, value: String,
    onValueChange: (String) -> Unit, placeholder: String) {
    Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
        .clip(RoundedCornerShape(24.dp)).background(StoneBase).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xFFEAE6CF)),
                contentAlignment = Alignment.Center) { Text(icon) }
            Column(modifier = Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f), letterSpacing = 2.sp)
                TextField(value = value, onValueChange = onValueChange,
                    placeholder = { Text(placeholder, color = ZenText.copy(alpha = 0.3f)) },
                    colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent, cursorColor = ZenDeep,
                        focusedTextColor = ZenDeep, unfocusedTextColor = ZenDeep),
                    modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
