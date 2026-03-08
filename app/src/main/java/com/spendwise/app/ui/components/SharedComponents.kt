package com.spendwise.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.spendwise.app.ui.theme.StoneBase

/**
 * Neumorphic raised surface — "pebble-raised" equivalent from the HTML.
 */
@Composable
fun PebbleRaised(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(cornerRadius), ambientColor = Color(0xFFE2D9C2), spotColor = Color(0xFFFFFFFF))
            .clip(RoundedCornerShape(cornerRadius))
            .background(StoneBase),
        content = content
    )
}

/**
 * Neumorphic recessed surface — "stone-recessed" equivalent from the HTML.
 */
@Composable
fun StoneRecessed(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(Color(0xFFF0EDD6)) // slightly darker to simulate inner shadow
            .padding(2.dp),
        content = content
    )
}

/**
 * Bottom navigation bar shared across Home, History, Export, Settings screens.
 */
@Composable
fun SpendWiseBottomNav(
    currentRoute: String,
    onHome: () -> Unit,
    onHistory: () -> Unit,
    onAdd: () -> Unit,
    onExport: () -> Unit,
    onSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        PebbleRaised(
            cornerRadius = 40.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavIcon(icon = "🏠", active = currentRoute == "home", onClick = onHome)
                NavIcon(icon = "📋", active = currentRoute == "history", onClick = onHistory)
                // Center add button
                Box(
                    modifier = Modifier.offset(y = (-16).dp)
                ) {
                    PebbleRaised(cornerRadius = 32.dp) {
                        Box(
                            modifier = Modifier.size(56.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            androidx.compose.material.icons.Icons
                            Text("+", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
                                color = com.spendwise.app.ui.theme.ZenDeep,
                                modifier = Modifier.offset(y = (-2).dp))
                        }
                    }
                    androidx.compose.foundation.clickable(indication=null, interactionSource=androidx.compose.foundation.interaction.MutableInteractionSource(), onClick=onAdd)
                }
                NavIcon(icon = "📤", active = currentRoute == "export", onClick = onExport)
                NavIcon(icon = "⚙️", active = currentRoute == "settings", onClick = onSettings)
            }
        }
    }
}

@Composable
private fun NavIcon(icon: String, active: Boolean, onClick: () -> Unit) {
    val bg = if (active) Color(0xFFE8E4CC) else Color.Transparent
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(bg)
            .padding(4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(icon, style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
    }
}
