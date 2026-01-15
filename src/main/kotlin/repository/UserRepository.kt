package com.taskmanagement.repository

import com.taskmanagement.model.User
import com.taskmanagement.model.Users
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import java.time.Instant

class UserRepository {

    fun findByEmail(email: String): User? = transaction {
        Users
            .select { Users.email eq email }
            .map {
                User(
                    id = it[Users.id].value,
                    email = it[Users.email]
                )
            }
            .singleOrNull()
    }

    fun create(email: String, hashedPassword: String): User = transaction {
        val id = Users.insertAndGetId {
            it[Users.email] = email
            it[Users.password] = hashedPassword
            it[Users.createdAt] = Instant.now()
        }.value

        User(id = id, email = email)
    }

    fun findAuthByEmail(email: String): Pair<Int, String>? = transaction {
        Users
            .select { Users.email eq email }
            .map {
                it[Users.id].value to it[Users.password]
            }
            .singleOrNull()
    }

}