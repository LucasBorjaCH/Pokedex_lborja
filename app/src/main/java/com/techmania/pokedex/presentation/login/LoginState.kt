package com.techmania.pokedex.presentation.login

data class LoginState(
    val usernameInput: String= "",
    val passwordInput: String= "",
    val errorMessage: String?= null,
    val isSuccess: Boolean= false
)