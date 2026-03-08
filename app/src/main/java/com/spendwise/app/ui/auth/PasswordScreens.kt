package com.spendwise.app.ui.auth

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.spendwise.app.ui.theme.*

@Composable
fun ForgotPasswordScreen(onSendOtp: () -> Unit, onSignIn: () -> Unit) {
    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(StoneBase).padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(64.dp))
        Text("Forgot Password", style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold, color = ZenDeep, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text("Enter your email to receive an OTP",
            style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.7f))
        Spacer(Modifier.height(32.dp))

        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFF0EDD6)).padding(24.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("EMAIL ADDRESS", style = MaterialTheme.typography.labelSmall,
                    color = ZenText.copy(alpha = 0.5f), letterSpacing = 2.sp)
                StoneInputField(value = email, onValueChange = { email = it },
                    placeholder = "Enter your email")
            }
        }

        Spacer(Modifier.height(32.dp))
        PebbleButton(text = "SEND OTP", onClick = onSendOtp)
        Spacer(Modifier.height(24.dp))
        Row {
            Text("Remember your password? ", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
            Text("Sign In", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = ZenDeep, modifier = Modifier.clickable { onSignIn() })
        }
    }
}

@Composable
fun ResetPasswordScreen(onSave: () -> Unit, onSignIn: () -> Unit) {
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    val vis = if (showPassword) androidx.compose.ui.text.input.VisualTransformation.None
    else androidx.compose.ui.text.input.PasswordVisualTransformation()

    Column(
        modifier = Modifier.fillMaxSize().background(StoneBase).padding(horizontal = 32.dp)
    ) {
        Spacer(Modifier.height(48.dp))
        Text("Reset Password", style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold, color = ZenDeep)
        Spacer(Modifier.height(4.dp))
        Text("Create a new secure password",
            style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
        Spacer(Modifier.height(32.dp))

        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFF0EDD6)).padding(24.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("NEW PASSWORD", style = MaterialTheme.typography.labelSmall,
                        color = ZenText.copy(alpha = 0.5f), letterSpacing = 2.sp)
                    StoneInputField(value = newPassword, onValueChange = { newPassword = it },
                        placeholder = "Enter new password", visualTransformation = vis)
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("CONFIRM PASSWORD", style = MaterialTheme.typography.labelSmall,
                        color = ZenText.copy(alpha = 0.5f), letterSpacing = 2.sp)
                    StoneInputField(value = confirmPassword, onValueChange = { confirmPassword = it },
                        placeholder = "Confirm new password", visualTransformation = vis)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = showPassword, onCheckedChange = { showPassword = it },
                            colors = CheckboxDefaults.colors(checkedColor = ZenText, uncheckedColor = ZenText.copy(alpha = 0.4f)))
                        Text("Show password", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        PebbleButton(text = "SAVE & SIGN IN", onClick = onSave)
        Spacer(Modifier.height(20.dp))
        Row {
            Text("Remember your password? ", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
            Text("Sign In", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = ZenDeep, modifier = Modifier.clickable { onSignIn() })
        }
    }
}
