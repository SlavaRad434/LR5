package com.example.lr5.domain.usecase

import com.example.lr5.domain.model.Flight
import com.example.lr5.domain.repository.FlightRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetFlightsUseCase(
    private val repository: FlightRepository
) {
    operator fun invoke(departureCode: String): Flow<List<Flight>> {

        return combine(
            repository.searchAirports(""),
            repository.getFavorites()
        ) { airports, favorites ->

            airports
                .filter { it.iataCode != departureCode }
                .map { arrival ->

                    val isFavorite = favorites.any {
                        it.departureCode == departureCode &&
                                it.destinationCode == arrival.iataCode
                    }

                    Flight(
                        departureCode = departureCode,
                        destinationCode = arrival.iataCode,
                        destinationName = arrival.name,
                        isFavorite = isFavorite
                    )
                }
        }
    }
}
