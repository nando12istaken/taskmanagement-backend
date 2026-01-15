package com.taskmanagement.model

import org.jetbrains.exposed.sql.javatime.timestamp
import org.jetbrains.exposed.dao.id.IntIdTable

object Users : IntIdTable("users") {

    val email = varchar("email", 255).uniqueIndex()
    val password = varchar("password", 255)
    val createdAt = timestamp("created_at")
}