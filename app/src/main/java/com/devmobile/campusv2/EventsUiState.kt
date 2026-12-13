
package com.devmobile.campusv2

sealed interface EventsContent {

    data class Success(
        val events: List<Event>
    ) : EventsContent

    data object Empty : EventsContent
}

data class EventsUiState(
    val content: EventsContent,
    val favoriteIds: Set<Int> = emptySet()
)
