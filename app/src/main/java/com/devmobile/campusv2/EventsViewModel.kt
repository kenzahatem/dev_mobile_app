
package com.devmobile.campusv2

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class EventsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        EventsUiState(
            content = if (sampleEvents.isEmpty()) {
                EventsContent.Empty
            } else {
                EventsContent.Success(sampleEvents)
            }
        )
    )

    val uiState: StateFlow<EventsUiState> =
        _uiState.asStateFlow()

    fun onFavoriteClick(eventId: Int) {
        val currentState = _uiState.value

        val updatedFavorites =
            if (eventId in currentState.favoriteIds) {
                currentState.favoriteIds - eventId
            } else {
                currentState.favoriteIds + eventId
            }

        _uiState.value = currentState.copy(
            favoriteIds = updatedFavorites
        )
    }
}
