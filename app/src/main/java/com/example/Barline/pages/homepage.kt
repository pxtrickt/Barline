package com.example.barline.pages

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.barline.theme.BarlineTheme
import com.example.barline.theme.LocalAppColorScheme
import com.example.barline.theme.LocalAppShape
import com.example.barline.theme.LocalAppTypography

@Composable
fun Homepage(
    name: String,
    grade: String,
    instrument: String
){
    val colors = LocalAppColorScheme.current
    val typography = LocalAppTypography.current


    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colors.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Welcome, $name", style = typography.titleLarge, color = colors.onBackground)
            Spacer(Modifier.height(8.dp))
            Text("Grade: $grade", style = typography.body, color = colors.onBackground)
            Spacer(Modifier.height(8.dp))
            Text("Instrument: $instrument", style = typography.body, color = colors.onBackground)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomepagePreview() {
    BarlineTheme {
        Homepage(
            name = "Jane Doe",
            grade = "Grade 8",
            instrument = "Violin"
        )
    }
}
