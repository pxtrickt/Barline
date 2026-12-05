package com.example.Barline.pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.barline.theme.LocalAppColorScheme
import com.example.barline.theme.LocalAppShape
import com.example.barline.theme.LocalAppTypography

@Composable
fun accountInfo(
    email: String,
    name: String,
    grade: String,
    instrument: String,
    isLoading: Boolean,
    errorMessage: String?,
    onEmailChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onGradeChange: (String) -> Unit,
    onInstrumentChange: (String) -> Unit,
    onSaveClick: () -> Unit,
) {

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
                "Enter Information",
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
                value = name,
                onValueChange = onNameChange,
                label = { Text("Name", color = colors.onBackground) },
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



            OutlinedButton(
                onClick = onSaveClick,
                enabled = !isLoading,
                shape = shapes.button,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.primary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save", style = typography.labelLarge)
            }

        }

    }







}