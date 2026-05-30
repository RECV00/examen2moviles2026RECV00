package com.example.examen_2_moviles_2026_recv00.data.repository

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<String>
    fun logout()
    fun isUserLoggedIn(): Boolean
}

class AuthRepositoryImpl : AuthRepository {
    private var token: String? = null

    override suspend fun login(email: String, password: String): Result<String> {
        // We simulate a successful login for any credential in this PoC
        token = "mock-token-123"
        return Result.success(token!!)
    }

    override fun logout() {
        token = null
    }

    override fun isUserLoggedIn(): Boolean = token != null
}
