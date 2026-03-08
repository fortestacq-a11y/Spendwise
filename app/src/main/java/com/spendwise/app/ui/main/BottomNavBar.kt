package com.spendwise.app.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.spendwise.app.navigation.Routes
import com.spendwise.app.ui.components.*
import com.spendwise.app.ui.theme.*

/* ──────────────────────────────────────────────────────────────────────────
   BOTTOM NAV BAR — matches the .nav-glass CSS in all main screen HTML files:
     background: rgba(248,244,225,0.85);
     backdrop-filter: blur(20px);
     border-top: 1px solid rgba(255,255,255,0.4);
     border-radius: 2.5rem
   ────────────────────────────────────────────────────────────────────────── */
@Composable
fun SpendWiseBottomNav(
    current: String,
    onHome: () -> Unit,
    onHistory: () -> Unit,
    onAdd: () -> Unit,
    onExport: () -> Unit,
    onSettings: () -> Unit,
) {
    // Outer padding matching the px-6 pb-8 in CSS
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 0.dp)
            .padding(bottom = 24.dp)
    ) {
        // nav-glass pill
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .clip(RoundedCornerShape(40.dp))
                .background(Color(0xD9F8F4E1)) // rgba(248,244,225,0.85)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                NavIconItem(icon = "🏠", label = "home",    active = current == Routes.HOME,    onClick = onHome)
                NavIconItem(icon = "📋", label = "history", active = current == Routes.HISTORY, onClick = onHistory)

                // ── Centre FAB: floats above the nav bar (-mt-10 in HTML) ───
                Box(modifier = Modifier.size(64.dp).offset(y = (-12).dp)) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .neuRaised(cornerRadius = 50.dp, elevation = 8.dp, blurRadius = 16.dp)
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { onAdd() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "+",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = QuicksandFontFamily
                            ),
                            color = ZenDeep
                        )
                    }
                }

                NavIconItem(icon = "📤", label = "export",   active = current == Routes.EXPORT,   onClick = onExport)
                NavIconItem(icon = "⚙️", label = "settings", active = current == Routes.SETTINGS, onClick = onSettings)
            }
        }
    }
}

@Composable
private fun NavIconItem(icon: String, label: String, active: Boolean, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = Modifier
            .size(48.dp)
            // Active → stone-recessed circle; Inactive → transparent
            .then(if (active) Modifier.neuCircleRecessed() else Modifier)
            .clickable(indication = null, interactionSource = interactionSource) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            icon,
            style = MaterialTheme.typography.titleMedium,
            color = if (active) ZenDeep else ZenText.copy(alpha = 0.4f)
        )
    }
}
