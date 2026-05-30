package com.example.examen_2_moviles_2026_recv00.data.di

import com.example.examen_2_moviles_2026_recv00.data.remote.ApiService
import com.example.examen_2_moviles_2026_recv00.data.remote.interceptor.MockInterceptor
import com.example.examen_2_moviles_2026_recv00.data.repository.AuthRepository
import com.example.examen_2_moviles_2026_recv00.data.repository.AuthRepositoryImpl
import com.example.examen_2_moviles_2026_recv00.data.repository.TicketRepository
import com.example.examen_2_moviles_2026_recv00.data.repository.TicketRepositoryImpl
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
    val ticketRepository: TicketRepository
    val authRepository: AuthRepository
}

class AppDataContainer : AppContainer {
    private val baseUrl = "https://api.panini2026.com/"

    private val client = OkHttpClient.Builder()
        .addInterceptor(MockInterceptor())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    override val ticketRepository: TicketRepository by lazy {
        TicketRepositoryImpl(apiService)
    }

    override val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl()
    }
}
