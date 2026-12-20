package com.example.lr5.domain.usecase

import com.example.lr5.domain.repository.FlightRepository

class ToggleFavoriteUseCase(
    private val repository: FlightRepository
) {
    suspend operator fun invoke(
        departureCode: String,
        destinationCode: String
    ) {
        repository.toggleFavorite(departureCode, destinationCode)
    }
}
