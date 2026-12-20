package com.example.lr5.domain.usecase

import com.example.lr5.data.local.entity.AirportEntity
import com.example.lr5.domain.repository.FlightRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SearchAirportsUseCase(
    private val repository: FlightRepository
) {
    operator fun invoke(query: String): Flow<List<com.example.lr5.domain.model.Airport>> {
        return repository.searchAirports(query).map { list ->
            list.map { com.example.lr5.domain.model.Airport(it.iataCode, it.name) }
        }
    }
}
