package com.example.challengeself.storage.data_store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DataViewModel(private val dataStore: DataStoreManager) : ViewModel() {
    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    init {
        viewModelScope.launch {
            dataStore.getName.collect {
                _name.value = it
            }
        }
    }

    fun saveName(newName: String){
        viewModelScope.launch {
            dataStore.saveName(newName)
        }
    }

    fun clearName(){
        viewModelScope.launch {
            dataStore.clearName()
        }
    }
}