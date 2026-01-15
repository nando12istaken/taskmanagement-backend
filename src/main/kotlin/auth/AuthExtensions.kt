package com.taskmanagement.auth

import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun ApplicationCall.userId(): Int {
    val principal = principal<JWTPrincipal>()
        ?: throw IllegalStateException("No principal")

    return principal.payload.getClaim("userId").asInt()
}
