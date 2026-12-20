package com.example.lr5.domain.repository

import com.example.lr5.data.local.entity.AirportEntity
import com.example.lr5.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow
interface FlightRepository {

    fun searchAirports(query: String): Flow<List<AirportEntity>>
    fun getFavorites(): Flow<List<FavoriteEntity>>
    suspend fun toggleFavorite(dep: String, dest: String)
    suspend fun isFavorite(dep: String, dest: String): Boolean
}
