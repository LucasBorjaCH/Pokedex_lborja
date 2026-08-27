package com.techmania.pokedex.presentation.login

import android.util.Log
import androidx.lifecycle.ViewModel
import com.techmania.pokedex.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel(
    private val loginUseCase: LoginUseCase= LoginUseCase()
): ViewModel(){

    private val _state= MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun onIntent(intent: LoginIntent){
        when(intent){
            is LoginIntent.OnUsernameChanged-> {
                _state.update { it.copy(usernameInput= intent.username, errorMessage= null) }
            }
            is LoginIntent.OnPasswordChanged -> {
                _state.update { it.copy(passwordInput = intent.password, errorMessage = null) }
            }

            LoginIntent.OnLoginClick -> performLogin()
        }
    }

    private fun performLogin(){
        val current= _state.value
        val isValid= loginUseCase(current.usernameInput, current.passwordInput)

        if(isValid){
            _state.update { it.copy(isSuccess = true, errorMessage = null) }
        }else{
            _state.update { it.copy(errorMessage= "Usuario o contraseña incorrectos") }
        }
    }
}