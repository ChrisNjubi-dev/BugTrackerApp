package com.example.bugtrackerapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Issue::class],
    version = 1,
    exportSchema = false
)
abstract class BugDatabase : RoomDatabase() {

    abstract fun issueDao(): IssueDao

}