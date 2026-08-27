package com.techmania.pokedex.presentation.login

sealed class LoginIntent {
    data class OnUsernameChanged(val username: String) : LoginIntent()
    data class OnPasswordChanged(val password: String) : LoginIntent()
    data object OnLoginClick : LoginIntent()
}