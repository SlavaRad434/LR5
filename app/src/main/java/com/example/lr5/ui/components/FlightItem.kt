package com.example.lr5.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.lr5.R
import com.example.lr5.domain.model.Flight

@Composable
fun FlightItem(
    flight: Flight,
    onFavoriteClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.space_xl)),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("${flight.departureCode} → ${flight.destinationCode}")
            Text(flight.destinationName, style = MaterialTheme.typography.bodySmall)
        }

        if (flight.isFavorite) {
            IconButton(onClick = onFavoriteClick) {
                Icon(Icons.Default.Favorite, contentDescription = null)
            }
        } else {
            IconButton(onClick = onFavoriteClick) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = null)
            }
        }
    }
}
