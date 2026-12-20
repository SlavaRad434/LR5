package com.example.lr5.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.lr5.R
import com.example.lr5.domain.model.Airport

@Composable
fun AirportSuggestionItem(
    airport: Airport,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(dimensionResource(R.dimen.space_xl))
    ) {
        Text(text = airport.iataCode, style = MaterialTheme.typography.titleMedium)
        Text(text = airport.name, style = MaterialTheme.typography.bodySmall)
    }

    Divider()
}
