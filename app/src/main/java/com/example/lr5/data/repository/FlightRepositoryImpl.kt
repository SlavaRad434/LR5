package com.example.lr5.data.repository

import com.example.lr5.data.local.dao.AirportDao
import com.example.lr5.data.local.dao.FavoriteDao
import com.example.lr5.data.local.entity.FavoriteEntity
import com.example.lr5.domain.repository.FlightRepository

class FlightRepositoryImpl(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao
) : FlightRepository {

    override fun searchAirports(query: String) =
        airportDao.searchAirports(query)

    override fun getFavorites() =
        favoriteDao.getAllFavorites()

    override suspend fun toggleFavorite(dep: String, dest: String) {
        val exists = favoriteDao.isFavorite(dep, dest)
        if (exists) {
            favoriteDao.deleteFavorite(dep, dest)
        } else {
            favoriteDao.insertFavorite(
                FavoriteEntity(
                    departureCode = dep,
                    destinationCode = dest
                )
            )
        }
    }

    override suspend fun isFavorite(dep: String, dest: String): Boolean {
        return favoriteDao.isFavorite(dep, dest)
    }
}
