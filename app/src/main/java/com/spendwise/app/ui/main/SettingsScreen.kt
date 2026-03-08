package com.spendwise.app.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.spendwise.app.navigation.Routes
import com.spendwise.app.ui.theme.*

@Composable
fun SettingsScreen(
    navController: NavHostController,
    onImportData: () -> Unit,
    onCurrency: () -> Unit,
    onLanguage: () -> Unit,
    onSwitchTheme: () -> Unit,
    onLogOut: () -> Unit
) {
    Scaffold(containerColor = StoneBase,
        bottomBar = {
            BottomNavBar(current = Routes.SETTINGS,
                onHome    = { navController.navigate(Routes.HOME) },
                onHistory = { navController.navigate(Routes.HISTORY) },
                onAdd     = { navController.navigate(Routes.ADD_TRANSACTION) },
                onExport  = { navController.navigate(Routes.EXPORT) },
                onSettings= {})
        }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            item {
                // Profile header
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 32.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Box(modifier = Modifier.size(80.dp).clip(CircleShape)
                        .background(Color(0xFFD4BD8B)), contentAlignment = Alignment.Center) {
                        Text("AS", style = MaterialTheme.typography.headlineMedium, color = StoneBase)
                    }
                    Column {
                        Text("Arjun Sharma", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = ZenText)
                        Text("PREMIUM MEMBER", style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f))
                    }
                }
            }
            item { SettingsItem(icon = "📥", title = "Import Data", subtitle = "In case of loss of data",    trailing = null, onClick = onImportData) }
            item { SettingsItem(icon = "₹",  title = "Choose Currency", trailing = "INR", onClick = onCurrency) }
            item { SettingsItem(icon = "🌐", title = "Change Language", trailing = "English", onClick = onLanguage) }
            item { SettingsItem(icon = "🎨", title = "Switch Theme", trailing = "Golden",  onClick = onSwitchTheme) }
            item {
                Spacer(Modifier.height(24.dp))
                Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
                    .clip(RoundedCornerShape(36.dp)).background(StoneBase)
                    .clickable { onLogOut() }.padding(vertical = 20.dp),
                    contentAlignment = Alignment.Center) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("🚪", style = MaterialTheme.typography.titleMedium)
                        Text("Log Out", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ZenRed)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SettingsItem(icon: String, title: String, subtitle: String? = null, trailing: String?, onClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
        .clip(RoundedCornerShape(24.dp)).background(StoneBase).clickable { onClick() }.padding(20.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEAE6CF)), contentAlignment = Alignment.Center) {
                    Text(icon, style = MaterialTheme.typography.titleMedium)
                }
                Column {
                    Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold), color = ZenText)
                    if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                if (trailing != null) Text(trailing, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = AccentGold.copy(alpha = 0.4f))
                Text("›", style = MaterialTheme.typography.titleMedium, color = AccentGold.copy(alpha = 0.4f))
            }
        }
    }
}
