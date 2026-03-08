package com.spendwise.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

// ── Shared back header ──────────────────────────────────────────────────────
@Composable
private fun BackHeader(onBack: () -> Unit) {
    Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(14.dp))
        .background(StoneBase).clickable { onBack() }, contentAlignment = Alignment.Center) {
        Text("‹", style = MaterialTheme.typography.headlineLarge, color = AccentGold)
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// IMPORT DATA
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ImportDataScreen(onBack: () -> Unit) {
    val sources = listOf("📱" to "From Device", "📧" to "From Mail", "📦" to "From Dropbox")

    Column(modifier = Modifier.fillMaxSize().background(StoneBase).padding(horizontal = 24.dp)) {
        Spacer(Modifier.height(24.dp))
        BackHeader(onBack)
        Spacer(Modifier.height(24.dp))
        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(32.dp))
            .background(Color(0xFFEAE6CF)).padding(vertical = 48.dp),
            contentAlignment = Alignment.Center) {
            Text("SELECT SOURCE", style = MaterialTheme.typography.labelSmall,
                color = AccentGold.copy(alpha = 0.6f), letterSpacing = 3.sp)
        }
        Spacer(Modifier.height(24.dp))
        sources.forEach { (icon, label) ->
            Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
                .background(StoneBase).padding(20.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(48.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFFEAE6CF)), contentAlignment = Alignment.Center) {
                            Text(icon, style = MaterialTheme.typography.titleMedium)
                        }
                        Text(label, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ZenText)
                    }
                    Text("›", style = MaterialTheme.typography.titleMedium, color = AccentGold.copy(alpha = 0.4f))
                }
            }
            Spacer(Modifier.height(16.dp))
        }
        Spacer(Modifier.weight(1f))
        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
            .background(StoneBase).padding(vertical = 20.dp).padding(bottom = 24.dp), contentAlignment = Alignment.Center) {
            Text("IMPORT NOW", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp), color = ZenCharcoal)
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// LANGUAGE SELECTION
// ─────────────────────────────────────────────────────────────────────────────
data class LangOption(val name: String, val subtitle: String)
val languages = listOf(
    LangOption("English",           "Default"),
    LangOption("Hindi - हिन्दी",    "Indian subcontinent"),
    LangOption("Spanish - Español", "Castellano"),
    LangOption("French - Français", "Français d'Europe"),
    LangOption("German - Deutsch",  "Standarddeutsch"),
    LangOption("Japanese - 日本語", "Nihongo"),
)

@Composable
fun LanguageSelectionScreen(onBack: () -> Unit) {
    var selected by remember { mutableStateOf("English") }
    Column(modifier = Modifier.fillMaxSize().background(StoneBase)) {
        Spacer(Modifier.height(24.dp))
        Box(modifier = Modifier.padding(horizontal = 24.dp)) { BackHeader(onBack) }
        Spacer(Modifier.height(16.dp))
        LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
            items(languages) { lang ->
                val isSelected = lang.name == selected
                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
                    .background(if (isSelected) Color(0xFFEAE6CF) else StoneBase)
                    .clickable { selected = lang.name }.padding(24.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text(lang.name, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = ZenText)
                            Text(lang.subtitle, style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.4f))
                        }
                        if (isSelected) Text("✓", style = MaterialTheme.typography.titleMedium, color = ZenText)
                    }
                }
            }
        }
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp)
            .clip(RoundedCornerShape(36.dp)).background(StoneBase).padding(vertical = 24.dp),
            contentAlignment = Alignment.Center) {
            Text("CONFIRM LANGUAGE", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 2.sp), color = ZenCharcoal)
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// CURRENCY SELECTION
// ─────────────────────────────────────────────────────────────────────────────
data class CurrencyOption(val name: String, val symbol: String)
val currencies = listOf(
    CurrencyOption("Indian Rupee",    "₹"),
    CurrencyOption("US Dollar",       "$"),
    CurrencyOption("Euro",            "€"),
    CurrencyOption("British Pound",   "£"),
    CurrencyOption("Japanese Yen",    "¥"),
    CurrencyOption("UAE Dirham",      "د.إ"),
    CurrencyOption("Australian Dollar","A$"),
)

@Composable
fun CurrencySelectionScreen(onBack: () -> Unit) {
    var selected by remember { mutableStateOf("Indian Rupee") }
    Column(modifier = Modifier.fillMaxSize().background(StoneBase)) {
        Spacer(Modifier.height(56.dp))
        Box(modifier = Modifier.padding(horizontal = 24.dp)) { BackHeader(onBack) }
        Spacer(Modifier.height(16.dp))
        LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
            items(currencies) { cur ->
                val isSelected = cur.name == selected
                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                    .background(if (isSelected) Color(0xFFEAE6CF) else StoneBase)
                    .clickable { selected = cur.name }.padding(24.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text(cur.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ZenText)
                            if (isSelected) Text("Primary Currency", style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f))
                        }
                        Text(cur.symbol, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = if (isSelected) ZenText else ZenText.copy(alpha = 0.6f))
                    }
                }
            }
        }
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp)
            .clip(RoundedCornerShape(36.dp)).background(StoneBase).padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
            Text("CONFIRM CURRENCY", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 2.sp), color = ZenCharcoal)
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// SWITCH THEME (sub-menu: Background, Text, Icon, Font)
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun SwitchThemeScreen(onBack: () -> Unit, onColourSelection: () -> Unit, onSelectFont: () -> Unit) {
    val items = listOf(
        Triple("🎨", "Background Color", "Zen Stone Base"),
        Triple("🔤", "Text Color",       "Muted Earth Tones"),
        Triple("✦",  "Icon Color",       "Golden Hour Accent"),
        Triple("🗛",  "Font Style",       "Plus Jakarta Sans"),
    )
    val actions = listOf(onColourSelection, onColourSelection, onColourSelection, onSelectFont)

    Column(modifier = Modifier.fillMaxSize().background(StoneBase).padding(horizontal = 16.dp)) {
        Spacer(Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(48.dp).clip(RoundedCornerShape(50.dp)).background(StoneBase)
                .clickable { onBack() }, contentAlignment = Alignment.Center) {
                Text("‹", style = MaterialTheme.typography.headlineLarge, color = AccentGold)
            }
        }
        Spacer(Modifier.height(8.dp))
        items.forEachIndexed { idx, (icon, title, subtitle) ->
            Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(36.dp))
                .background(StoneBase).clickable { actions[idx]() }.padding(24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFFEAE6CF)), contentAlignment = Alignment.Center) {
                            Text(icon, style = MaterialTheme.typography.titleMedium)
                        }
                        Column {
                            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ZenText)
                            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f))
                        }
                    }
                    Text("›", style = MaterialTheme.typography.titleMedium, color = AccentGold.copy(alpha = 0.3f))
                }
            }
            Spacer(Modifier.height(16.dp))
        }
        Spacer(Modifier.weight(1f))
        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
            .background(StoneBase).padding(vertical = 20.dp).padding(bottom = 32.dp), contentAlignment = Alignment.Center) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("✓", color = ZenText)
                Text("APPLY CHANGES", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 2.sp), color = ZenCharcoal)
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// COLOUR SELECTION (colour wheel)
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ColourSelectionScreen(onBack: () -> Unit) {
    var hexValue by remember { mutableStateOf("F5F5DC") }
    Column(modifier = Modifier.fillMaxSize().background(StoneBase), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(48.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(50.dp)).background(StoneBase)
                .clickable { onBack() }, contentAlignment = Alignment.Center) {
                Text("←", style = MaterialTheme.typography.titleMedium, color = AccentGold)
            }
            Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(50.dp)).background(StoneBase),
                contentAlignment = Alignment.Center) { Text("🎨") }
        }
        Spacer(Modifier.height(32.dp))
        // Colour wheel representation
        Box(modifier = Modifier.size(240.dp).clip(androidx.compose.foundation.shape.CircleShape)
            .background(brush = androidx.compose.ui.graphics.Brush.sweepGradient(listOf(
                Color.Red, Color(0xFFFF8000), Color.Yellow, Color.Green,
                Color.Cyan, Color.Blue, Color.Magenta, Color.Red))),
            contentAlignment = Alignment.Center) {
            Box(modifier = Modifier.size(200.dp).clip(androidx.compose.foundation.shape.CircleShape)
                .background(brush = androidx.compose.ui.graphics.Brush.radialGradient(listOf(Color.White, Color.Transparent))))
        }
        Spacer(Modifier.height(40.dp))
        Text("HEX CODE", style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.6f), letterSpacing = 3.sp)
        Spacer(Modifier.height(12.dp))
        Box(modifier = Modifier.widthIn(max = 240.dp).fillMaxWidth().padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(24.dp)).background(Color(0xFFEAE6CF)).padding(horizontal = 20.dp, vertical = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("#", style = MaterialTheme.typography.titleMedium.copy(color = AccentGold.copy(alpha = 0.4f)))
                TextField(value = hexValue, onValueChange = { if (it.length <= 6) hexValue = it },
                    colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = ZenDeep, focusedTextColor = ZenText, unfocusedTextColor = ZenText),
                    textStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = 3.sp),
                    modifier = Modifier.fillMaxWidth())
            }
        }
        Spacer(Modifier.height(32.dp))
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).clip(RoundedCornerShape(36.dp))
            .background(StoneBase).padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
            Text("SELECT COLOR", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 3.sp), color = ZenText)
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// SELECT FONT
// ─────────────────────────────────────────────────────────────────────────────
data class FontOption(val name: String, val subtitle: String)
val fontOptions = listOf(
    FontOption("Montserrat",      "Geometric Sans-Serif"),
    FontOption("Playfair Display","Elegant High-Contrast"),
    FontOption("Inter",           "Functional & Clean"),
    FontOption("Lora",            "Balanced Contemporary Serif"),
    FontOption("Roboto",          "Modern Mechanical Serif"),
)

@Composable
fun SelectFontScreen(onBack: () -> Unit) {
    var selected by remember { mutableStateOf("Playfair Display") }
    Column(modifier = Modifier.fillMaxSize().background(StoneBase)) {
        Spacer(Modifier.height(48.dp))
        Box(modifier = Modifier.padding(horizontal = 24.dp)) { BackHeader(onBack) }
        Spacer(Modifier.height(16.dp))
        Text("TYPOGRAPHY LIBRARY", style = MaterialTheme.typography.labelSmall,
            color = AccentGold.copy(alpha = 0.6f), modifier = Modifier.padding(horizontal = 24.dp))
        Spacer(Modifier.height(12.dp))
        LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
            items(fontOptions) { font ->
                val isSelected = font.name == selected
                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                    .background(if (isSelected) Color(0xFFEAE6CF) else StoneBase)
                    .clickable { selected = font.name }.padding(24.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text(font.name, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = ZenText)
                            Text(font.subtitle, style = MaterialTheme.typography.labelSmall, color = AccentGold.copy(alpha = 0.5f))
                        }
                        Box(modifier = Modifier.size(24.dp).clip(RoundedCornerShape(50.dp)).background(Color(0xFFEAE6CF)), contentAlignment = Alignment.Center) {
                            if (isSelected) Text("•", color = ZenText, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
        Box(modifier = Modifier.fillMaxWidth().padding(16.dp).clip(RoundedCornerShape(16.dp))
            .background(StoneBase).padding(vertical = 20.dp), contentAlignment = Alignment.Center) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("CONFIRM FONT", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 2.sp), color = ZenText)
                Text("✓", color = ZenText)
            }
        }
    }
}
