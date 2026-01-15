package com.taskmanagement.auth


import com.taskmanagement.repository.UserRepository
import com.taskmanagement.util.PasswordUtil

class AuthService(
    private val userRepository: UserRepository = UserRepository()
) {

    fun register(email: String, password: String) {
        val existing = userRepository.findByEmail(email)
        if (existing != null) {
            throw IllegalStateException("Email already registered")
        }

        val hashedPassword = PasswordUtil.hash(password)
        userRepository.create(email, hashedPassword)
    }

    fun login(email: String, password: String): Int {
        val authData = userRepository.findAuthByEmail(email)
            ?: throw IllegalStateException("Invalid credentials")

        val (userId, hashedPassword) = authData

        val valid = PasswordUtil.verify(password, hashedPassword)
        if (!valid) throw IllegalStateException("Invalid credentials")

        return userId
    }

}
