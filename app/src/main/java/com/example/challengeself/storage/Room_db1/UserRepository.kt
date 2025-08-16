package com.example.challengeself.storage.Room_db1

import androidx.lifecycle.LiveData

class UserRepository(private val userDao: userDao) {

    val readAllData: LiveData<List<user>> = userDao.readAllData()

    suspend fun addUser(user: user){
        userDao.addUser(user)
    }
    suspend fun deleteUser(user: user){
        userDao.deleteUser(user)
    }

    suspend fun updateUser(user: user){
        userDao.updateUser(user)
    }

}