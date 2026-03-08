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
import androidx.navigation.NavHostController
import com.spendwise.app.navigation.Routes
import com.spendwise.app.ui.theme.*

@Composable
fun ExportScreen(navController: NavHostController) {
    var selectedFormat by remember { mutableStateOf("Excel") }

    Scaffold(containerColor = StoneBase,
        bottomBar = {
            BottomNavBar(current = Routes.EXPORT,
                onHome    = { navController.navigate(Routes.HOME) },
                onHistory = { navController.navigate(Routes.HISTORY) },
                onAdd     = { navController.navigate(Routes.ADD_TRANSACTION) },
                onExport  = {},
                onSettings= { navController.navigate(Routes.SETTINGS) })
        }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(32.dp))

            // Format selection
            Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(32.dp)).background(StoneBase).padding(24.dp)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("SELECT FORMAT", style = MaterialTheme.typography.labelSmall,
                        color = AccentGold.copy(alpha = 0.6f), letterSpacing = 3.sp)
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        FormatCard(emoji = "📊", label = "Excel",
                            selected = selectedFormat == "Excel",
                            onClick = { selectedFormat = "Excel" })
                        FormatCard(emoji = "📄", label = "PDF",
                            selected = selectedFormat == "PDF",
                            onClick = { selectedFormat = "PDF" })
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // Date range
            Text("RANGE SELECTION", style = MaterialTheme.typography.labelSmall,
                color = AccentGold.copy(alpha = 0.6f), letterSpacing = 2.sp,
                modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                .background(Color(0xFFEAE6CF)).padding(horizontal = 24.dp, vertical = 20.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("📅", style = MaterialTheme.typography.titleMedium)
                        Text("Jan 24 — Dec 24", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ZenText)
                    }
                    Text("⇑⇓", color = AccentGold.copy(alpha = 0.4f))
                }
            }

            Spacer(Modifier.height(48.dp))

            // Export button
            Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                .background(StoneBase).padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("EXPORT", style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold, letterSpacing = 3.sp), color = ZenText)
                    Text("⬇", style = MaterialTheme.typography.titleMedium, color = ZenText)
                }
            }
        }
    }
}

@Composable
private fun FormatCard(emoji: String, label: String, selected: Boolean, onClick: () -> Unit) {
    val bg = if (selected) Color(0xFFEAE6CF) else StoneBase
    Box(modifier = Modifier.width(112.dp).clip(RoundedCornerShape(20.dp)).background(bg)
        .clickable { onClick() }.padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(emoji, style = MaterialTheme.typography.titleMedium.copy(fontSize = 24.sp))
            Text(label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = ZenText)
        }
    }
}
