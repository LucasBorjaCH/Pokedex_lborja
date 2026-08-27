package com.techmania.pokedex

import android.app.Application
import com.techmania.pokedex.di.AppContainer

class PokedexApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppContainer.init(this)
    }
}