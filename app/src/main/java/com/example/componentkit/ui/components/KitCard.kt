package com.example.componentkit.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Composable
fun KitCard(
    title: String, subtitle: String, expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit, modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null, details: @Composable ColumnScope.() -> Unit
) {
    ElevatedCard(
        onClick = { onExpandedChange(!expanded) },
        shape = MaterialTheme.shapes.large,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp).animateContentSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text (
                            subtitle,
                    style =
                        MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                trailing?.invoke()
            }
            if (expanded) {
                Column(Modifier.padding(top = 12.dp)) { details() }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardCollapsedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Juan Dela Cruz",
                subtitle = "Student ID: 2024-0001",
                expanded = false,
                onExpandedChange = {},
                details = {
                    Text("Course: BS Information Technology")
                    Text("Year Level: 3rd Year")
                }
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardExpandedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Juan Dela Cruz",
                subtitle = "Student ID: 2024-0001",
                expanded = true,
                onExpandedChange = {},
                details = {
                    Text("Course: BS Information Technology")
                    Text("Year Level: 3rd Year")
                    Text("Status: Active")
                }
            )
        }
    }
}