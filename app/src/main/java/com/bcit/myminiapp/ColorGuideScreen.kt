package com.bcit.myminiapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ColorSchemeInfoPage() {
    val schemes = listOf(
        "Monochrome" to "Different shades of a single color.",
        "Monochrome Dark" to "Darker shades of one color.",
        "Monochrome Light" to "Lighter tints of one color.",
        "Analogic" to "Colors next to each other on the color wheel.",
        "Complement" to "Opposite colors on the color wheel.",
        "Analogic Complement" to "Analogic colors + one opposite color.",
        "Triad" to "Three evenly spaced colors on the wheel.",
        "Quad" to "Four evenly spaced colors on the wheel."
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Color Scheme Info", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))

        schemes.forEach { (name, desc) ->
            Text(name, fontSize = 18.sp)
            Text(desc, fontSize = 14.sp, modifier = Modifier.padding(bottom = 12.dp))
        }
    }
}
