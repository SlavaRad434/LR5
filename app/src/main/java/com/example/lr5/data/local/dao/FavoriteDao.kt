package com.example.lr5.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.lr5.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query(
        """
        SELECT *
        FROM favorite
        """
    )
    fun getAllFavorites(): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(
        favorite: FavoriteEntity
    )

    @Query(
        """
        DELETE FROM favorite
        WHERE
            departure_code = :departureCode
            AND
            destination_code = :destinationCode
        """
    )
    suspend fun deleteFavorite(
        departureCode: String,
        destinationCode: String
    )

    @Query(
        """
        SELECT EXISTS(
            SELECT 1
            FROM favorite
            WHERE
                departure_code = :departureCode
                AND
                destination_code = :destinationCode
        )
        """
    )
    suspend fun isFavorite(
        departureCode: String,
        destinationCode: String
    ): Boolean

    @Query(
        """
        DELETE FROM favorite
        """
    )
    suspend fun clearFavorites()
}
