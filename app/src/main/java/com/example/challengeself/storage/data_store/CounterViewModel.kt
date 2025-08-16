package com.example.challengeself.storage.data_store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CounterViewModel(private val dataStore: CounterDataStore): ViewModel() {

    private val _counter = MutableStateFlow(0)
    val counter: StateFlow<Int> = _counter

    init {
        viewModelScope.launch {
            dataStore.counter.collect {
                _counter.value = it
            }
        }
    }

    fun incrementCounter(){
        viewModelScope.launch {
            dataStore.saveCounter(_counter.value+1)
        }
    }

    fun decrementCounter(){
        viewModelScope.launch {
            if (_counter.value > 0){
                dataStore.saveCounter(_counter.value -1)
            }
        }
    }

    fun resetCounter(){
        viewModelScope.launch {
            dataStore.resetCounter()
        }
    }

}