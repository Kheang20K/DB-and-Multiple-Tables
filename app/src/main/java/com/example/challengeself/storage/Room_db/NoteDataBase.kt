package com.example.challengeself.storage.Room_db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [NoteData::class], version = 1, exportSchema = false)
abstract class NoteDataBase: RoomDatabase(){
    abstract fun noteDao(): NoteDao
}

object NoteDataBaseProvider {
    private var INSTANCE: NoteDataBase? = null
    fun getDatabase(context: Context): NoteDataBase{
        return INSTANCE?: synchronized (this){
            Room.databaseBuilder(
                context.applicationContext,
                NoteDataBase::class.java,
                "note_database"
            ).build().also { INSTANCE = it }
        }
    }
}