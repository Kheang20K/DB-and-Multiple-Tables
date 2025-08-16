package com.example.challengeself.storage.data_store

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CounterDataStore (private val context: Context){

    companion object{
        private val COUNTER_KEY = intPreferencesKey("counter_value")
    }

    val counter: Flow<Int> = context.dataStore2.data.map { prefs ->
        prefs[COUNTER_KEY] ?:0
    }

    suspend fun saveCounter(value: Int){
        context.dataStore2.edit { prefs ->
            prefs[COUNTER_KEY] = value
        }
    }

    suspend fun resetCounter(){
        context.dataStore2.edit { prefs ->
            prefs[COUNTER_KEY] =0
        }
    }

}

