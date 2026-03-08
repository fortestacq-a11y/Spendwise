package com.spendwise.app.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.spendwise.app.navigation.Routes
import com.spendwise.app.ui.components.*
import com.spendwise.app.ui.theme.*

/* ──────────────────────────────────────────────────────────────────────────
   HOME SCREEN  — matches main/home/code.html exactly
   ────────────────────────────────────────────────────────────────────────── */
@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold(
        containerColor = StoneBase,
        bottomBar = {
            SpendWiseBottomNav(
                current    = Routes.HOME,
                onHome     = {},
                onHistory  = { navController.navigate(Routes.HISTORY) },
                onAdd      = { navController.navigate(Routes.ADD_TRANSACTION) },
                onExport   = { navController.navigate(Routes.EXPORT) },
                onSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))

            // ── Balance card: stone-recessed rounded-[3rem] ─────────────────
            // CSS: box-shadow: inset 6px 6px 12px #E2D9C2, inset -6px -6px 12px #FFFFFF
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp)
                    .neuRecessed(cornerRadius = 40.dp)
                    .padding(vertical = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "TOTAL BALANCE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = AccentGold.copy(alpha = 0.6f),
                            letterSpacing = 4.sp
                        )
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            "₹64,120",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontFamily = QuicksandFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize   = 46.sp
                            ),
                            color = ZenText
                        )
                        Text(
                            ".00",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontFamily = QuicksandFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize   = 24.sp
                            ),
                            color = ZenText.copy(alpha = 0.4f),
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    // stone-surface pill badge
                    Box(
                        modifier = Modifier
                            .neuRaised(cornerRadius = 50.dp, elevation = 4.dp, blurRadius = 8.dp)
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("↑", style = MaterialTheme.typography.labelSmall, color = AccentGold)
                            Text(
                                "Growing +3.8%",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    letterSpacing = 2.sp, fontWeight = FontWeight.Bold
                                ),
                                color = AccentGold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // ── Section header ───────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "SPENDING CATEGORIES",
                    style = MaterialTheme.typography.labelSmall.copy(
                        letterSpacing = 3.sp, fontWeight = FontWeight.Bold
                    ),
                    color = AccentGold.copy(alpha = 0.6f)
                )
                Text("⊞", style = MaterialTheme.typography.titleMedium, color = AccentGold.copy(alpha = 0.5f))
            }

            Spacer(Modifier.height(16.dp))

            // ── 2-column category grid ───────────────────────────────────────
            // CSS: .pebble-card { box-shadow: 6px 6px 12px, -6px -6px 12px; border-radius: 2rem }
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement   = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(horizontal = 4.dp)
            ) {
                items(spendingCategories) { cat ->
                    HomeCategoryCard(cat)
                }
            }
        }
    }
}

@Composable
fun HomeCategoryCard(cat: Category) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            // pebble-card with border-radius 2rem
            .neuRaised(cornerRadius = 32.dp, elevation = 6.dp, blurRadius = 12.dp)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon container: stone-recessed circle
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .neuCircleRecessed()
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(cat.icon, style = MaterialTheme.typography.titleMedium)
            }
            Spacer(Modifier.height(10.dp))
            Text(
                cat.name.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                color = AccentGold.copy(alpha = 0.6f)
            )
            Spacer(Modifier.height(2.dp))
            Text(
                cat.amount,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontFamily = QuicksandFontFamily, fontWeight = FontWeight.Bold, fontSize = 17.sp
                ),
                color = ZenText
            )
        }
    }
}

// ─── Category data ─────────────────────────────────────────────────────────
data class Category(val icon: String, val name: String, val amount: String)

val spendingCategories = listOf(
    Category("🌿", "Wellness",   "₹12,420"),
    Category("🏡", "Living",     "₹24,800"),
    Category("🍽",  "Dining",    "₹8,150"),
    Category("✈",  "Travel",    "₹15,200"),
    Category("📚", "Education",  "₹4,500"),
    Category("🛍",  "Shopping",  "₹9,340"),
    Category("🛒", "Groceries",  "₹6,880"),
    Category("💫", "Others",     "₹2,110"),
)
