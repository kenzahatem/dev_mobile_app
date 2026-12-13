
package com.devmobile.campusv2

import android.util.Log
import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

import com.devmobile.campusv2.ui.theme.MyApplicationTheme

private const val TAG = "Campus"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventListScreen(
    events: List<Event>,
    favoriteIds: Set<Int>,
    onFavoriteToggle: (Int) -> Unit
) {

    // État de la recherche
    val searchState = rememberSaveable {
        mutableStateOf("")
    }

    // Catégories disponibles
    val categories = events
        .map { it.category }
        .distinct()

    // Catégorie sélectionnée
    var selectedCategory by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    // Filtrage par titre et catégorie
    val filteredEvents = events.filter { event ->
        event.title.contains(searchState.value, ignoreCase = true) &&
                (selectedCategory == null || event.category == selectedCategory)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Campus") }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Recherche
            item {
                SearchField(state = searchState)
                Text("${filteredEvents.size} résultats")
            }

            // Catégories
            item {
                CategoryRow(
                    categories = categories,
                    selected = selectedCategory,
                    onCategorySelect = { category ->
                        selectedCategory =
                            if (selectedCategory == category) null
                            else category
                    }
                )
            }

            // Nombre de favoris
            item {
                Text(
                    text = "Mes favoris : ${favoriteIds.size}",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            // Liste des événements
            items(
                items = filteredEvents,
                key = { event -> event.id }
            ) { event ->

                EventCard(
                    event = event,
                    isFavorite = event.id in favoriteIds,
                    onFavoriteClick = {
                        onFavoriteToggle(event.id)
                    },
                    onClick = {
                        Log.d(TAG, "Clic sur événement ${event.id}")
                    },
                    onBook = {
                        Log.d(TAG, "Réservation événement ${event.id}")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

// Preview avec un état de favoris vide
@Preview(showBackground = true, name = "Catalogue clair")
@Composable
fun EventListLightPreview() {
    MyApplicationTheme {
        EventListScreen(
            events = sampleEvents,
            favoriteIds = emptySet(),
            onFavoriteToggle = {}
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Catalogue sombre"
)
@Composable
fun EventListDarkPreview() {
    MyApplicationTheme(darkTheme = true) {
        EventListScreen(
            events = sampleEvents,
            favoriteIds = emptySet(),
            onFavoriteToggle = {}
        )
    }
}
