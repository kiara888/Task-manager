package com.example.taskmanager

import androidx.room.Database
import andriodx.room.RoomDatabase

@Database(entities = [Task::class],version = 1, exportSchema =
abstract class  TaskDatabase: RoomDatabase() {
    abstract fun taskDao(): TaskDao

}
