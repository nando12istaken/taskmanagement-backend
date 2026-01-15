package com.taskmanagement.model

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.javatime.timestamp

object Tasks : IntIdTable("tasks") {

    val title = varchar("title", 255)
    val description = text("description").nullable()
    val completed = bool("completed").default(false)

    val userId = integer("user_id")

    val createdAt = timestamp("created_at")
}
