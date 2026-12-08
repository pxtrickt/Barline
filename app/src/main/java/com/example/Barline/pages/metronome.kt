package com.example.Barline.pages

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.barline.theme.BarlineTheme
import com.example.barline.theme.LocalAppColorScheme
import com.example.barline.theme.LocalAppTypography

@Composable
fun metronome(
    tempo: Int,
    onPlay: () -> Unit,
    onStop: () -> Unit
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
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Tempo: $tempo BPM", style = typography.titleLarge, color = colors.onBackground)
            Spacer(Modifier.height(16.dp))
            Button(onClick = onPlay) {
                Text("Play", style = typography.labelLarge)
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onStop) {
                Text("Stop", style = typography.labelLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MetronomePreview() {
    BarlineTheme {
        metronome(
            tempo = 120,
            onPlay = {},
            onStop = {}
        )
    }
}
