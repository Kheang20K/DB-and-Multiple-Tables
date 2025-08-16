package com.example.challengeself.storage.data_store

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DataStoreManager(private val context : Context) {

    companion object{
        val USER_NAME = stringPreferencesKey("user_name")
    }

//    saveData

    suspend fun saveName(name: String){
        context.dataStore.edit { prefs ->
            prefs[USER_NAME] = name
        }
    }

    suspend fun clearName(){
        context.dataStore.edit { prefs ->
            prefs.remove(USER_NAME)
        }
    }

    val getName: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[USER_NAME]?: ""
    }
}