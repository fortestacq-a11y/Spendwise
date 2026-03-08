package com.spendwise.app.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.spendwise.app.ui.theme.*

@Composable
fun SignUpScreen(onSignUp: () -> Unit, onSignIn: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().background(StoneBase)
            .verticalScroll(rememberScrollState()).padding(horizontal = 32.dp)
    ) {
        Spacer(Modifier.height(48.dp))
        Text("Create account", style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold, color = ZenDeep)
        Spacer(Modifier.height(4.dp))
        Text("Start your journey to abundance",
            style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
        Spacer(Modifier.height(32.dp))

        Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFF0EDD6)).padding(24.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("FULL NAME", style = MaterialTheme.typography.labelSmall,
                        color = ZenText.copy(alpha = 0.5f), letterSpacing = 2.sp)
                    StoneInputField(value = name, onValueChange = { name = it },
                        placeholder = "Enter your name")
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("EMAIL ADDRESS", style = MaterialTheme.typography.labelSmall,
                        color = ZenText.copy(alpha = 0.5f), letterSpacing = 2.sp)
                    StoneInputField(value = email, onValueChange = { email = it },
                        placeholder = "Enter your email", keyboardType = KeyboardType.Email)
                }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("PASSWORD", style = MaterialTheme.typography.labelSmall,
                        color = ZenText.copy(alpha = 0.5f), letterSpacing = 2.sp)
                    StoneInputField(value = password, onValueChange = { password = it },
                        placeholder = "Enter your password",
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation())
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = showPassword, onCheckedChange = { showPassword = it },
                            colors = CheckboxDefaults.colors(checkedColor = ZenText, uncheckedColor = ZenText.copy(alpha = 0.4f)))
                        Text("Show password", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        PebbleButton(text = "Sign Up", onClick = onSignUp)
        Spacer(Modifier.height(24.dp))
        OrDivider()
        Spacer(Modifier.height(20.dp))
        GoogleButton()
        Spacer(Modifier.height(32.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically) {
            Text("I agree with ", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.7f))
            Text("Terms & Condition", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = ZenDeep)
        }
        Spacer(Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Text("Already have an account? ", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
            Text("Sign In", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = ZenDeep, modifier = Modifier.clickable { onSignIn() })
        }
        Spacer(Modifier.height(40.dp))
    }
}
