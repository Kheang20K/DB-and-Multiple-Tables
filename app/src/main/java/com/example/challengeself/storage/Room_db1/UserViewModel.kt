package com.example.challengeself.storage.Room_db1

import android.R.attr.id
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel(application: Application): AndroidViewModel(application){

    internal val readAllData: LiveData<List<user>>


    private val repository: UserRepository

    init {
        val userDao = UserDataBase.getDatabase(application).userDao()
        repository= UserRepository(userDao)
        readAllData = repository.readAllData

    }

    fun addUser(firstName: String, lastName: String, age: String){
        val newUser = user(
            id = 0,
            firstName = firstName,
            lastName = lastName,
            age = age.toIntOrNull()?:0
        )
        viewModelScope.launch {
            repository.addUser(newUser)
        }
    }

    fun deleteUser(user: user){
        viewModelScope.launch {
            repository.deleteUser(user)
        }
    }

    fun updateUser(user: user){
        viewModelScope.launch {
            repository.updateUser(user)
        }
    }




}