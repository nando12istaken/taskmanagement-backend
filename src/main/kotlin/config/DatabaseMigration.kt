package com.taskmanagement.config

import com.taskmanagement.model.Tasks
import com.taskmanagement.model.Users
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseMigration {

    fun migrate() {
        println(">>> RUNNING DATABASE MIGRATION <<<")
        transaction {
            SchemaUtils.create(Users, Tasks)
        }
    }
}
