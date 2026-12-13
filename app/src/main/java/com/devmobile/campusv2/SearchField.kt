package com.devmobile.campusv2

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier

@Composable
fun SearchField(
    state: MutableState<String>,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = state.value,
        onValueChange = { state.value = it },
        modifier = modifier.fillMaxWidth(),
        label = { Text("Rechercher un événement") },
        singleLine = true,
        trailingIcon = {
            if (state.value.isNotEmpty()) {
                TextButton(
                    onClick = { state.value = "" }
                ) {
                    Text("Effacer")
                }
            }
        }
    )
}
