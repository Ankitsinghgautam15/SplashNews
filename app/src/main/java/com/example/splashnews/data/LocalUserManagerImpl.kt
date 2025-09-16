package com.example.splashnews.data

import android.content.Context
import com.example.splashnews.domain.LocalUsermanager
import kotlinx.coroutines.flow.Flow
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

class LocalUserManagerImpl(private val context: Context): LocalUsermanager {
    override suspend fun saveAppEntry() {
        context.dataStore.edit { preferences ->
            preferences[UserPreferences.APP_ENTRY] = true
        }
    }

    override fun getAppEntry(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[UserPreferences.APP_ENTRY] ?: false
        }
    }
}

private val Context.dataStore : DataStore<Preferences> by preferencesDataStore(name = "user_settings")

private object UserPreferences {
    val APP_ENTRY = booleanPreferencesKey("app_entry")
}
