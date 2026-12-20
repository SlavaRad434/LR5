package com.example.lr5.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.lr5.data.local.entity.AirportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {

    @Query(
        """
        SELECT *
        FROM airport
        WHERE
            LOWER(iata_code) LIKE LOWER('%' || :query || '%')
            OR
            LOWER(name) LIKE LOWER('%' || :query || '%')
        ORDER BY passengers DESC
        LIMIT 10
        """
    )
    fun searchAirports(
        query: String
    ): Flow<List<AirportEntity>>

    @Query(
        """
        SELECT *
        FROM airport
        WHERE iata_code = :iataCode
        LIMIT 1
        """
    )
    suspend fun getAirportByIata(
        iataCode: String
    ): AirportEntity?

    @Query(
        """
        SELECT *
        FROM airport
        WHERE id = :id
        LIMIT 1
        """
    )
    suspend fun getAirportById(
        id: Int
    ): AirportEntity?

    @Query(
        """
        SELECT *
        FROM airport
        ORDER BY passengers DESC
        """
    )
    fun getAllAirports(): Flow<List<AirportEntity>>
}
