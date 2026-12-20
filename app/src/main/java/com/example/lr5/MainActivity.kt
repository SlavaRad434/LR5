package com.example.lr5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.lr5.data.local.database.AppDatabase
import com.example.lr5.data.datastore.SearchPreferences
import com.example.lr5.data.repository.FlightRepositoryImpl
import com.example.lr5.domain.usecase.*
import com.example.lr5.ui.screen.FlightSearchScreen
import com.example.lr5.ui.viewmodel.FlightViewModel
import com.example.lr5.ui.viewmodel.FlightViewModelFactory
import com.example.lr5.ui.theme.FlightSearchTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "flight_search.db"
        )
            .createFromAsset("database/flight_search.db")
            .build()

        val repository = FlightRepositoryImpl(
            airportDao = db.airportDao(),
            favoriteDao = db.favoriteDao()
        )

        val preferences = SearchPreferences(applicationContext)

        val searchAirportsUseCase = SearchAirportsUseCase(repository)
        val getFlightsUseCase = GetFlightsUseCase(repository)
        val getFavoritesUseCase = GetFavoritesUseCase(repository)
        val toggleFavoriteUseCase = ToggleFavoriteUseCase(repository)

        val factory = FlightViewModelFactory(
            searchAirportsUseCase,
            getFlightsUseCase,
            getFavoritesUseCase,
            toggleFavoriteUseCase,
            preferences
        )

        setContent {
            FlightSearchTheme {
                val viewModel: FlightViewModel = viewModel(factory = factory)

                FlightSearchScreen(viewModel = viewModel)
            }
        }
    }
}
