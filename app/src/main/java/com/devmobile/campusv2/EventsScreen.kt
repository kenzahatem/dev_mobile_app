
package com.devmobile.campusv2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun EventsScreen(
    eventsViewModel: EventsViewModel = viewModel()
) {
    val uiState by eventsViewModel.uiState.collectAsStateWithLifecycle()

    when (val content = uiState.content) {

        is EventsContent.Success -> {
            EventListScreen(
                events = content.events,
                favoriteIds = uiState.favoriteIds,
                onFavoriteToggle = { eventId ->
                    eventsViewModel.onFavoriteClick(eventId)
                }
            )
        }

        EventsContent.Empty -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Aucun événement disponible")
            }
        }
    }
}
