package com.example.barline.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.Barline.ui.components.SoundPlayer
import com.example.barline.theme.BarlineTheme
import com.example.barline.theme.LocalAppColorScheme
import com.example.barline.theme.LocalAppShape
import com.example.barline.theme.LocalAppTypography

@Composable
fun WelcomeScreen(
    onCreateAccountClick: () -> Unit,
    onLoginClick: () -> Unit,
) {
    val context = LocalContext.current
    val colors = LocalAppColorScheme.current
    val typography = LocalAppTypography.current
    val shapes = LocalAppShape.current

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colors.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Welcome to Barline!",
                style = typography.titleLarge,
                color = colors.onBackground
            )
            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    SoundPlayer.playButton(context)
                    onCreateAccountClick()
                },
                shape = shapes.button,
                colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create Account", style = typography.labelLarge)
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    SoundPlayer.playButton(context)
                    onLoginClick()
                },
                shape = shapes.button,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.secondary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Log In", style = typography.labelLarge)
            }
        }
    }
}

@Composable
fun welcome(
    onCreateAccountClick: () -> Unit = {},
    onLoginClick: () -> Unit = {},
) {
    WelcomeScreen(
        onCreateAccountClick = onCreateAccountClick,
        onLoginClick = onLoginClick
    )
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    BarlineTheme {
        WelcomeScreen(onCreateAccountClick = {}, onLoginClick = {})
    }
}
