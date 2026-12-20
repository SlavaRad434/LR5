package com.example.lr5.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lr5.data.datastore.SearchPreferences
import com.example.lr5.domain.usecase.GetFavoritesUseCase
import com.example.lr5.domain.usecase.GetFlightsUseCase
import com.example.lr5.domain.usecase.ToggleFavoriteUseCase
import com.example.lr5.domain.usecase.SearchAirportsUseCase

class FlightViewModelFactory(
    private val searchAirportsUseCase: SearchAirportsUseCase,
    private val getFlightsUseCase: GetFlightsUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val preferences: SearchPreferences
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(FlightViewModel::class.java)) {
            return FlightViewModel(
                searchAirportsUseCase,
                getFlightsUseCase,
                getFavoritesUseCase,
                toggleFavoriteUseCase,
                preferences
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
