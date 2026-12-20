package com.example.lr5.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lr5.domain.model.Flight
import com.example.lr5.domain.usecase.GetFlightsUseCase
import com.example.lr5.domain.usecase.GetFavoritesUseCase
import com.example.lr5.domain.usecase.SearchAirportsUseCase
import com.example.lr5.domain.usecase.ToggleFavoriteUseCase
import com.example.lr5.data.datastore.SearchPreferences
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FlightViewModel(
    private val searchAirportsUseCase: SearchAirportsUseCase,
    private val getFlightsUseCase: GetFlightsUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val preferences: SearchPreferences
) : ViewModel() {

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    private val _selectedAirport = MutableStateFlow("")

    val airports = _searchText
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query -> searchAirportsUseCase(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val flights = _selectedAirport
        .flatMapLatest { code ->
            if (code.isBlank()) flowOf(emptyList())
            else getFlightsUseCase(code)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favorites = getFavoritesUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            preferences.lastQuery
                .filter { it.isNotBlank() }
                .collect { saved ->
                    _searchText.value = saved
                    _selectedAirport.value = saved
                }
        }
    }

    fun updateSearch(text: String) {
        _searchText.value = text
    }

    fun selectAirport(code: String) {
        _selectedAirport.value = code

        viewModelScope.launch {
            preferences.saveQuery(code)
        }
    }

    fun toggleFavorite(flight: Flight) {
        viewModelScope.launch {
            toggleFavoriteUseCase(
                departureCode = flight.departureCode,
                destinationCode = flight.destinationCode
            )
        }
    }
}
