package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Composable
fun KitTextField(value: String,
                 onValueChange: (String) -> Unit, label: String,
                 modifier: Modifier = Modifier, errorMessage: String? = null, leadingIcon: ImageVector? = null
) {
    OutlinedTextField( value = value,
        onValueChange = onValueChange, label = { Text(label) },
        leadingIcon = leadingIcon?.let { icon -> { Icon(icon, contentDescription = null) } },
        isError = errorMessage != null,
        supportingText = errorMessage?.let { msg -> { Text(msg) } }, singleLine = true,
        shape = MaterialTheme.shapes.small, modifier = modifier.fillMaxWidth()
    )
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp)) {
                KitTextField(
                    value = "John Cedrick Tuiza",
                    onValueChange = {},
                    label = "Full Name"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp)) {
                KitTextField(
                    value = "jctuiza04@gmail.com",
                    onValueChange = {},
                    label = "Email Address",
                    errorMessage = "Please enter a valid email address."
                )
            }
        }
    }
}
