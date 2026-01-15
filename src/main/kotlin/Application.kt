package com.taskmanagement

import com.taskmanagement.auth.authRoutes
import com.taskmanagement.config.DatabaseFactory
import com.taskmanagement.config.DatabaseMigration
import io.ktor.server.application.*
import io.ktor.server.netty.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import com.taskmanagement.config.configureSecurity
import com.taskmanagement.tasks.taskRoutes

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {

    install(CallLogging)

    install(ContentNegotiation) {
        json(
            Json {
                prettyPrint = true
                ignoreUnknownKeys = true
            }
        )
    }

    val dbConfig = environment.config.config("database")

    DatabaseFactory.init(
        url = dbConfig.property("url").getString(),
        driver = dbConfig.property("driver").getString(),
        user = dbConfig.property("user").getString(),
        password = dbConfig.property("password").getString()
    )

    DatabaseMigration.migrate()
    configureSecurity()

    routing {
        authRoutes()
        taskRoutes()
    }
}
