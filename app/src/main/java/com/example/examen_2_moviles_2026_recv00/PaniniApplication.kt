package com.example.examen_2_moviles_2026_recv00

import android.app.Application
import com.example.examen_2_moviles_2026_recv00.data.di.AppContainer
import com.example.examen_2_moviles_2026_recv00.data.di.AppDataContainer

class PaniniApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer()
    }
}
