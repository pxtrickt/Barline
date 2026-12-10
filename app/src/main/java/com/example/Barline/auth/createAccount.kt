package com.example.barline.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.barline.theme.BarlineTheme
import com.example.barline.theme.LocalAppColorScheme
import com.example.barline.theme.LocalAppShape
import com.example.barline.theme.LocalAppTypography
import com.example.Barline.ui.components.SoundPlayer
import androidx.compose.ui.platform.LocalContext

@Composable
fun CreateAccount(
    email: String,
    password: String,
    name: String,
    grade: String,
    instrument: String,
    onNameChange: (String) -> Unit,
    onGradeChange: (String) -> Unit,
    onInstrumentChange: (String) -> Unit,
    isLoading: Boolean,
    errorMessage: String?,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onCreateAccountClick: () -> Unit
) {
    val colors = LocalAppColorScheme.current
    val typography = LocalAppTypography.current
    val shapes = LocalAppShape.current
    val context = LocalContext.current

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
                "Barline",
                style = typography.titleLarge,
                color = colors.onBackground
            )
            Spacer(Modifier.height(24.dp))

            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text("Email", color = colors.onBackground) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                label = { Text("Password", color = colors.onBackground) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                label = { Text("Username", color = colors.onBackground) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = grade,
                onValueChange = onGradeChange,
                label = { Text("Grade", color = colors.onBackground) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = instrument,
                onValueChange = onInstrumentChange,
                label = { Text("Instrument", color = colors.onBackground) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier.fillMaxWidth()
            )

            if (errorMessage != null) {
                Spacer(Modifier.height(8.dp))
                Text(errorMessage, color = colors.error, style = typography.body)
            }

            OutlinedButton(
                onClick = {
                    SoundPlayer.playButton(context)
                    onCreateAccountClick()
                },
                enabled = !isLoading,
                shape = shapes.button,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.primary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Create Account", style = typography.labelLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CreateAccountPreview() {
    BarlineTheme {
        CreateAccount(
            email = "test@example.com",
            password = "password123",
            name = "musicuser1",
            grade = "Grade 5",
            instrument = "Piano",
            onNameChange = {},
            onGradeChange = {},
            onInstrumentChange = {},
            isLoading = false,
            errorMessage = null,
            onEmailChange = {},
            onPasswordChange = {},
            onCreateAccountClick = {}
        )
    }
}
