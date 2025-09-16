package com.example.modulbagiana.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun ModulBagianATheme(content: @Composable () -> Unit) {
    MaterialTheme(
        // gunakan Colors/Shapes/Typography yang sudah ada di file template
        content = content
    )
}
