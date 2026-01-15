package com.taskmanagement.auth

import com.taskmanagement.util.JwtUtil
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Route.authRoutes() {

    val authService = AuthService()

    post("/auth/register") {
        val request = call.receive<RegisterRequest>()

        try {
            authService.register(request.email, request.password)
            call.respond(HttpStatusCode.Created, "User registered successfully")
        } catch (e: IllegalStateException) {
            call.respond(HttpStatusCode.Conflict, e.message ?: "Conflict")
        }
    }

    post("/auth/login") {
        val request = call.receive<LoginRequest>()

        try {
            val userId = authService.login(request.email, request.password)

            val jwtConfig = call.application.environment.config.config("jwt")

            val token = JwtUtil.generateToken(
                userId = userId,
                secret = jwtConfig.property("secret").getString(),
                issuer = jwtConfig.property("issuer").getString(),
                audience = jwtConfig.property("audience").getString()
            )

            call.respond(mapOf("token" to token))
        } catch (e: IllegalStateException) {
            call.respond(HttpStatusCode.Unauthorized, "Invalid credentials")
        }
    }

}
