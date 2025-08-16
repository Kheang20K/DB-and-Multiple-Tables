package com.example.challengeself.philipp_storage

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.challengeself.philipp_storage.entity.Director
import com.example.challengeself.philipp_storage.entity.School
import com.example.challengeself.philipp_storage.entity.Student
import com.example.challengeself.philipp_storage.entity.Subject
import com.example.challengeself.philipp_storage.entity.relations.StudentSubjectCrossRef


@Database(
    entities = [
        School::class,
        Student::class,
        Director::class,
        Subject::class,
        StudentSubjectCrossRef::class
    ],
    version = 1
)
abstract class SchoolDataBase: RoomDatabase() {

    abstract val schoolDao: SchoolDao

    companion object{
        @Volatile
        private var INSTANCE: SchoolDataBase ?= null
        fun getInstance(context: Context) : SchoolDataBase{
            synchronized (this){
                return INSTANCE?: Room.databaseBuilder(
                    context.applicationContext,
                    SchoolDataBase::class.java,
                    "school_DB"
                ).build().also {
                    INSTANCE = it
                }
            }
        }

    }

}