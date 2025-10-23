package com.example.taskmanager

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import androidx.room.OnConflictStrategy


interface TaskDao {
    val onConflictStrategy: Any

    @Query("SELECT * FROM Task ORDER BY timestamp DESC")
    fun getallTask(): Flow<List<Task>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(taskDao: TaskDao: Task)

    @Delete
    suspend fun deleteTask(note: Note )

    @Query("*DELETE FROM notes")
    suspend fun deleteAllTask()

    fun getAllTask(): Flow<List<Note>>
}