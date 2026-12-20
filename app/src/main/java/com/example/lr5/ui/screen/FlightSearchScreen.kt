package com.example.lr5.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.lr5.domain.model.Flight
import com.example.lr5.ui.component.*
import com.example.lr5.R
import com.example.lr5.ui.viewmodel.FlightViewModel

@Composable
fun FlightSearchScreen(
    viewModel: FlightViewModel
) {
    val flights by viewModel.flights.collectAsState()
    val search by viewModel.searchText.collectAsState()
    val airports by viewModel.airports.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        OutlinedTextField(
            value = search,
            onValueChange = viewModel::updateSearch,
            modifier = Modifier.fillMaxWidth(),
            label = { Text (stringResource(R.string.search_label)) },
            singleLine = true
        )

        when {
            search.isBlank() -> {
                if (favorites.isEmpty()) {
                    EmptyState(stringResource(R.string.empty_state_message))
                } else {
                    LazyColumn {
                        items(favorites) { fav ->

                            val flight = Flight(
                                departureCode = fav.departureCode,
                                destinationCode = fav.destinationCode,
                                destinationName = airports.find { it.iataCode == fav.destinationCode }?.name ?: "",
                                isFavorite = true
                            )
                            FlightItem(
                                flight = flight,
                                onFavoriteClick = {
                                    viewModel.toggleFavorite(flight)
                                }
                            )
                        }
                    }
                }
            }

            else -> {
                if (airports.isNotEmpty()) {
                    LazyColumn {
                        items(airports) { airport ->
                            AirportSuggestionItem(
                                airport = airport,
                                onClick = {
                                    viewModel.selectAirport(airport.iataCode)
                                }
                            )
                        }
                    }
                }

                if (flights.isEmpty() && search.isNotBlank()) {
                    EmptyState(stringResource(R.string.no_flights_found))
                }

                LazyColumn {
                    items(flights) { flight ->
                        FlightItem(
                            flight = flight,
                            onFavoriteClick = {
                                viewModel.toggleFavorite(flight)
                            }
                        )
                    }
                }
            }
        }
    }
}
