package com.example.bugtrackerapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Issue::class],
    version = 1
)

abstract class IssueDatabase : RoomDatabase() {

    abstract fun issueDao(): IssueDao

}