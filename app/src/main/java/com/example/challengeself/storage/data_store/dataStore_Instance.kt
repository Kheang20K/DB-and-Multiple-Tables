package com.example.challengeself.storage.data_store

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "settings")

val Context.dataStore2 by preferencesDataStore(name = "counter_prefs")