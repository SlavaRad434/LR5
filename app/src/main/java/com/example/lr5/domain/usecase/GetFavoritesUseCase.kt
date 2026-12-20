package com.example.lr5.domain.usecase

import com.example.lr5.domain.model.Favorite
import com.example.lr5.domain.repository.FlightRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetFavoritesUseCase(
    private val repository: FlightRepository
) {
    operator fun invoke(): Flow<List<Favorite>> {
        return repository.getFavorites().map { list ->
            list.map { Favorite(it.departureCode, it.destinationCode) }
        }
    }
}
