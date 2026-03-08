package com.spendwise.app.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun VerifyAccountScreen(onVerify: () -> Unit, onChangeEmail: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(StoneBase).padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(80.dp))
        Text("Verify Account", style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold, color = ZenDeep, textAlign = TextAlign.Center)
        Spacer(Modifier.height(12.dp))
        Text("Enter the 6-digit code sent to your email",
            style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f),
            textAlign = TextAlign.Center, modifier = Modifier.widthIn(max = 200.dp))
        Spacer(Modifier.height(40.dp))

        OtpRow()

        Spacer(Modifier.height(24.dp))
        Text("Resend Code", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = ZenCharcoal.copy(alpha = 0.7f),
            modifier = Modifier.clickable { })
        Spacer(Modifier.height(40.dp))
        PebbleButton(text = "Verify", onClick = onVerify)
        Spacer(Modifier.height(20.dp))
        Row {
            Text("Wrong email address? ", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
            Text("Change it", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = ZenDeep, modifier = Modifier.clickable { onChangeEmail() })
        }
    }
}

@Composable
fun VerifyOTPScreen(onVerify: () -> Unit, onSignIn: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(StoneBase).padding(horizontal = 32.dp),
    ) {
        Spacer(Modifier.height(96.dp))
        Text("Verify OTP", style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold, color = ZenDeep)
        Spacer(Modifier.height(8.dp))
        Text("Enter the 6-digit code sent to your email",
            style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
        Spacer(Modifier.height(40.dp))
        OtpRow()
        Spacer(Modifier.height(20.dp))
        Text("Resend OTP", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = ZenCharcoal.copy(alpha = 0.6f), modifier = Modifier.clickable { })
        Spacer(Modifier.height(64.dp))
        PebbleButton(text = "VERIFY", onClick = onVerify)
        Spacer(Modifier.height(24.dp))
        Row {
            Text("Back to ", style = MaterialTheme.typography.bodySmall, color = ZenText.copy(alpha = 0.6f))
            Text("Sign In", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = ZenDeep, modifier = Modifier.clickable { onSignIn() })
        }
    }
}

@Composable
private fun OtpRow() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(6) {
            Box(
                modifier = Modifier.size(48.dp).clip(CircleShape)
                    .background(Color(0xFFEAE6CF)),
                contentAlignment = Alignment.Center
            ) {
                Text("•", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp), color = ZenDeep)
            }
        }
    }
}
