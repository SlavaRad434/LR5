package com.example.lr5.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SearchPreferences(private val context: Context) {

    private val Context.dataStore by preferencesDataStore("search_prefs")

    private val LAST_QUERY = stringPreferencesKey("last_query")

    suspend fun saveQuery(query: String) {
        context.dataStore.edit {
            it[LAST_QUERY] = query
        }
    }

    val lastQuery: Flow<String> =
        context.dataStore.data.map {
            it[LAST_QUERY] ?: ""
        }
}
