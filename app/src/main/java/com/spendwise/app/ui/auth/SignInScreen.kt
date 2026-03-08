package com.spendwise.app.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.spendwise.app.ui.components.*
import com.spendwise.app.ui.theme.*

/* ──────────────────────────────────────────────────────────────────────────
   SIGN IN SCREEN
   Matches: before/signin/code.html exactly
   ────────────────────────────────────────────────────────────────────────── */
@Composable
fun SignInScreen(
    onSignIn: () -> Unit,
    onForgotPassword: () -> Unit,
    onSignUp: () -> Unit
) {
    var email       by remember { mutableStateOf("") }
    var password    by remember { mutableStateOf("") }
    var showPw      by remember { mutableStateOf(false) }
    var termsChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StoneBase)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Header ──────────────────────────────────────────────────────────
        Spacer(Modifier.height(48.dp))
        Text(
            text = "  Welcome back",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontFamily = QuicksandFontFamily, fontSize = 36.sp, fontWeight = FontWeight.Bold
            ),
            color = ZenDeep,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "          Sign in to manage your finances",
            style = MaterialTheme.typography.bodySmall,
            color = ZenText.copy(alpha = 0.6f),
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Spacer(Modifier.height(32.dp))

        // ── Stone-recessed form card ─────────────────────────────────────────
        // CSS: box-shadow: inset 8px 8px 16px #E2D9C2, inset -8px -8px 16px #FFFFFF
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .neuRecessed(cornerRadius = 28.dp)
                .padding(28.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {

                // Email field
                AuthInputSection(
                    label = "EMAIL ADDRESS",
                    value = email,
                    onValueChange = { email = it },
                    placeholder = "Enter your email",
                    keyboardType = KeyboardType.Email
                )

                // Password field
                AuthInputSection(
                    label = "PASSWORD",
                    value = password,
                    onValueChange = { password = it },
                    placeholder = "Enter your password",
                    visualTransformation = if (showPw) VisualTransformation.None else PasswordVisualTransformation()
                )

                // Show password checkbox
                Row(verticalAlignment = Alignment.CenterVertically) {
                    NeuCheckbox(checked = showPw, onCheckedChange = { showPw = it })
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Show password",
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = QuicksandFontFamily),
                        color = ZenText.copy(alpha = 0.6f)
                    )
                }

                // Forgot password — right-aligned
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Text(
                        "Forgot Password?",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = QuicksandFontFamily, fontWeight = FontWeight.SemiBold
                        ),
                        color = ZenCharcoal.copy(alpha = 0.7f),
                        modifier = Modifier.clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) { onForgotPassword() }
                    )
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        // ── Sign In button: pebble-raised-soft ──────────────────────────────
        // CSS: box-shadow: 10px 10px 20px #E2D9C2, -10px -10px 20px #FFFFFF
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .neuPill()
                .clickable { onSignIn() }
                .padding(vertical = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Sign In",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontFamily = QuicksandFontFamily, fontWeight = FontWeight.Bold,
                    fontSize = 18.sp, letterSpacing = 1.sp
                ),
                color = ZenCharcoal
            )
        }

        Spacer(Modifier.height(28.dp))

        // ── Divider ──────────────────────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Divider(modifier = Modifier.weight(1f), color = StoneDark.copy(alpha = 0.4f), thickness = 1.dp)
            Text(
                "Or continue with",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 3.sp),
                color = ZenText.copy(alpha = 0.4f)
            )
            Divider(modifier = Modifier.weight(1f), color = StoneDark.copy(alpha = 0.4f), thickness = 1.dp)
        }

        Spacer(Modifier.height(24.dp))

        // ── Google button: pebble-social ─────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
                .neuSocial()
                .clickable { /* Google Sign In */ }
                .padding(vertical = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            GoogleLogoSvg()
        }

        Spacer(Modifier.height(32.dp))

        // ── Terms checkbox ───────────────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NeuCheckbox(checked = termsChecked, onCheckedChange = { termsChecked = it })
            Spacer(Modifier.width(12.dp))
            Text(
                "I agree with ",
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = QuicksandFontFamily),
                color = ZenText.copy(alpha = 0.7f)
            )
            Text(
                "Terms & Condition",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontFamily = QuicksandFontFamily, fontWeight = FontWeight.Bold,
                    textDecoration = TextDecoration.Underline
                ),
                color = ZenDeep
            )
        }

        Spacer(Modifier.height(20.dp))

        // ── Sign up link ─────────────────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                "Don't have an account? ",
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = QuicksandFontFamily),
                color = ZenText.copy(alpha = 0.6f)
            )
            Text(
                "Sign Up",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontFamily = QuicksandFontFamily, fontWeight = FontWeight.Bold
                ),
                color = ZenDeep,
                modifier = Modifier.clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) { onSignUp() }
            )
        }

        Spacer(Modifier.height(40.dp))
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// SHARED AUTH WIDGETS
// ─────────────────────────────────────────────────────────────────────────────

/** Stone recessed input container + text field */
@Composable
fun AuthInputSection(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp),
            color = ZenText.copy(alpha = 0.5f)
        )
        // pebble-raised input box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .neuRaised(cornerRadius = 20.dp, elevation = 6.dp, blurRadius = 14.dp)
                .padding(horizontal = 20.dp, vertical = 4.dp)
        ) {
            TextField(
                value          = value,
                onValueChange  = onValueChange,
                placeholder    = { Text(placeholder, color = ZenText.copy(alpha = 0.3f), fontFamily = QuicksandFontFamily) },
                colors         = TextFieldDefaults.colors(
                    focusedContainerColor   = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor   = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor             = ZenDeep,
                    focusedTextColor        = ZenDeep,
                    unfocusedTextColor      = ZenDeep,
                ),
                textStyle       = MaterialTheme.typography.bodySmall.copy(fontFamily = QuicksandFontFamily, fontSize = 14.sp),
                singleLine      = true,
                modifier        = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                visualTransformation = visualTransformation
            )
        }
    }
}

/** Neumorphic checkbox matching HTML .checkbox-custom */
@Composable
fun NeuCheckbox(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Box(
        modifier = Modifier
            .size(18.dp)
            .run { if (checked) neuRaised(cornerRadius = 6.dp, elevation = 2.dp, blurRadius = 5.dp) else neuRecessed(cornerRadius = 6.dp) }
            .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onCheckedChange(!checked) },
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Text("✓", style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.ExtraBold), color = ZenText)
        }
    }
}

/** Google G logo as text (coloured) */
@Composable
fun GoogleLogoSvg() {
    Row(horizontalArrangement = Arrangement.Center) {
        Text("G", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp), color = Color(0xFF4285F4))
        Text("o", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp), color = Color(0xFFEA4335))
        Text("o", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp), color = Color(0xFFFBBC05))
        Text("g", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp), color = Color(0xFF4285F4))
        Text("l", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp), color = Color(0xFF34A853))
        Text("e", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 22.sp), color = Color(0xFFEA4335))
    }
}

/** Full-width pebble button */
@Composable
fun PebbleButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .neuPill()
            .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onClick() }
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            style = MaterialTheme.typography.titleSmall.copy(
                fontFamily = QuicksandFontFamily, fontWeight = FontWeight.Bold,
                fontSize = 18.sp, letterSpacing = 1.sp
            ),
            color = ZenCharcoal
        )
    }
}

/** Or divider */
@Composable
fun OrDivider() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
    ) {
        Divider(modifier = Modifier.weight(1f), color = StoneDark.copy(alpha = 0.4f), thickness = 1.dp)
        Text("Or continue with", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 3.sp), color = ZenText.copy(alpha = 0.4f))
        Divider(modifier = Modifier.weight(1f), color = StoneDark.copy(alpha = 0.4f), thickness = 1.dp)
    }
}

/** Google button */
@Composable
fun GoogleButton() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp)
            .neuSocial()
            .clickable { }
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) { GoogleLogoSvg() }
}
