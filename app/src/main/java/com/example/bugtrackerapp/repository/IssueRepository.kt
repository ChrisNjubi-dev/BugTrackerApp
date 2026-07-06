package com.example.bugtrackerapp.repository

import com.example.bugtrackerapp.data.Issue
import com.example.bugtrackerapp.data.IssueDao

class IssueRepository(
    private val issueDao: IssueDao
) {

    suspend fun insertIssue(issue: Issue) {
        issueDao.insertIssue(issue)
    }

    suspend fun updateIssue(issue: Issue) {
        issueDao.updateIssue(issue)
    }

    suspend fun deleteIssue(issue: Issue) {
        issueDao.deleteIssue(issue)
    }

    fun getAllIssues() = issueDao.getAllIssues()

} 