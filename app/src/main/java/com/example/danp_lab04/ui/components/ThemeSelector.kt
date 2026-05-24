package com.example.danp_lab04.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.danp_lab04.ui.theme.AppThemeMode

@Composable
fun ThemeSelector(
    onThemeSelected: (AppThemeMode) -> Unit
) {
    val themes = listOf(
        ThemeItem("Blue", Color(0xFF005AC1), AppThemeMode.BLUE),
        ThemeItem("Green", Color(0xFF006D3B), AppThemeMode.GREEN),
        ThemeItem("Purple", Color(0xFF4F378A), AppThemeMode.PURPLE),
        ThemeItem("Orange", Color(0xFF8B5000), AppThemeMode.ORANGE)
    )

    LazyRow(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(themes) { theme ->
            Surface(
                modifier = Modifier.clickable { onThemeSelected(theme.mode) },
                shape = CircleShape,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(modifier = Modifier.size(12.dp).background(theme.color, CircleShape))
                    Text(theme.name, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

data class ThemeItem(val name: String, val color: Color, val mode: AppThemeMode)
