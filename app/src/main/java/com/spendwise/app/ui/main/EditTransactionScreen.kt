package com.spendwise.app.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun EditTransactionScreen(onBack: () -> Unit) {
    var isExpense by remember { mutableStateOf(true) }
    var title by remember { mutableStateOf("Organic Bistro") }
    var category by remember { mutableStateOf("Dining") }

    Column(modifier = Modifier.fillMaxSize().background(StoneBase)) {
        // Back button
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(14.dp))
                .background(StoneBase).clickable { onBack() }, contentAlignment = Alignment.Center) {
                Text("‹", style = MaterialTheme.typography.headlineLarge, color = AccentGold)
            }
        }

        // Amount card
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(40.dp)).background(Color(0xFFEFEBD5))
            .padding(vertical = 32.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("THE AMOUNT", style = MaterialTheme.typography.labelSmall,
                    color = AccentGold.copy(alpha = 0.6f), letterSpacing = 3.sp)
                Spacer(Modifier.height(8.dp))
                Text("₹1,850.00", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 44.sp),
                    color = ZenCharcoal, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(24.dp))

        // Type toggle
        Text("TRANSACTION TYPE", style = MaterialTheme.typography.labelSmall,
            color = AccentGold.copy(alpha = 0.5f), modifier = Modifier.padding(horizontal = 32.dp))
        Spacer(Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ToggleTypeBtn("INCOME", !isExpense, { isExpense = false }, ZenGreen, Modifier.weight(1f))
            ToggleTypeBtn("EXPENSE", isExpense, { isExpense = true }, ZenRed, Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))

        // Fields
        EditField(label = "TITLE",    value = title,    onValueChange = { title = it },    trailingIcon = "✏️")
        Spacer(Modifier.height(12.dp))
        EditField(label = "CATEGORY", value = category, onValueChange = { category = it }, trailingIcon = "⌄")
        Spacer(Modifier.height(12.dp))
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(28.dp)).background(StoneBase).padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("DATE & TIME", style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f))
                    Text("Today, 01:20 PM", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ZenText)
                }
                Text("📅", style = MaterialTheme.typography.titleMedium, color = AccentGold.copy(alpha = 0.3f))
            }
        }

        Spacer(Modifier.weight(1f))

        // Action buttons
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(modifier = Modifier.weight(1f).clip(RoundedCornerShape(28.dp))
                .background(StoneBase).padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
                Text("DELETE", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp), color = ZenText.copy(alpha = 0.4f))
            }
            Box(modifier = Modifier.weight(1f).clip(RoundedCornerShape(28.dp))
                .background(StoneBase).clickable { onBack() }.padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
                Text("SAVE CHANGES", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp), color = ZenCharcoal)
            }
        }
    }
}

@Composable
private fun ToggleTypeBtn(text: String, active: Boolean, onClick: () -> Unit, color: Color, modifier: Modifier) {
    val bg = if (active) Color(0xFFEAE6CF) else StoneBase
    Box(modifier = modifier.clip(RoundedCornerShape(16.dp)).background(bg).clickable { onClick() }
        .padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
        Text(text, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp), color = color)
    }
}

@Composable
private fun EditField(label: String, value: String, onValueChange: (String) -> Unit, trailingIcon: String) {
    Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).clip(RoundedCornerShape(28.dp))
        .background(StoneBase).padding(20.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f), letterSpacing = 2.sp)
                TextField(value = value, onValueChange = onValueChange,
                    colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = ZenDeep, focusedTextColor = ZenText, unfocusedTextColor = ZenText),
                    textStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.fillMaxWidth())
            }
            Text(trailingIcon, color = AccentGold.copy(alpha = 0.3f))
        }
    }
}
