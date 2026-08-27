package com.techmania.pokedex.domain.usecase

class LoginUseCase {
    operator fun invoke(username: String, password: String): Boolean {
        return username == "admin" && password == "123456"
    }
}