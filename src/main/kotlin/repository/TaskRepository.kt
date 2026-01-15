package com.taskmanagement.repository

import com.taskmanagement.model.Task
import com.taskmanagement.model.Tasks
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import java.time.Instant


class TaskRepository {

    fun create(
        title: String,
        description: String?,
        userId: Int
    ): Task = transaction {

        val id = Tasks.insertAndGetId {
            it[Tasks.title] = title
            it[Tasks.description] = description
            it[Tasks.completed] = false
            it[Tasks.userId] = userId
            it[Tasks.createdAt] = Instant.now()
        }.value

        Task(id, title, description, false)
    }

    fun findByUser(userId: Int): List<Task> = transaction {
        Tasks.select { Tasks.userId eq userId }
            .map {
                Task(
                    it[Tasks.id].value,
                    it[Tasks.title],
                    it[Tasks.description],
                    it[Tasks.completed]
                )
            }
    }

    fun findByIdAndUser(taskId: Int, userId: Int): Boolean = transaction {
        Tasks.select {
            (Tasks.id eq taskId) and (Tasks.userId eq userId)
        }.count() > 0
    }

    fun update(
        taskId: Int,
        title: String,
        description: String?,
        completed: Boolean
    ): Boolean = transaction {
        Tasks.update({ Tasks.id eq taskId }) {
            it[Tasks.title] = title
            it[Tasks.description] = description
            it[Tasks.completed] = completed
        } > 0
    }

    fun delete(taskId: Int): Boolean = transaction {
        Tasks.deleteWhere { Tasks.id eq taskId } > 0
    }

}
