package com.example.bugtrackerapp.data

import androidx.room.*

@Dao
interface IssueDao {

    @Insert
    suspend fun insertIssue(issue: Issue)

    @Query("SELECT * FROM issues")
    suspend fun getAllIssues(): List<Issue>

    @Update
    suspend fun updateIssue(issue: Issue)

    @Delete
    suspend fun deleteIssue(issue: Issue)

}