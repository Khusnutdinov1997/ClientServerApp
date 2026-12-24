package com.example.clientserver.data.local.pref

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.clientserver.domain.repository.DataStoreOperation
import com.example.clientserver.utils.Constants.PREFERENCES_KEY
import com.example.clientserver.utils.Constants.PREFERENCES_NAME
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.IOException

val Context.datastore: DataStore<Preferences> by preferencesDataStore(PREFERENCES_NAME)

class DataStoreOperationImpl(
    context: Context
) : DataStoreOperation {
    private val datastore = context.datastore

    private object PreferencesKey {
        val onboardingKey = booleanPreferencesKey(PREFERENCES_KEY)
    }

    override suspend fun saveOnBoardingState(complete: Boolean) {
        datastore.edit { preferences ->
            preferences[PreferencesKey.onboardingKey] = complete
        }
    }

    override fun readeOnboardingState(): Flow<Boolean> {
        return datastore.data.catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }.map { preferences ->
            val onboardingState = preferences[PreferencesKey.onboardingKey] ?: false
            onboardingState
        }
    }

}