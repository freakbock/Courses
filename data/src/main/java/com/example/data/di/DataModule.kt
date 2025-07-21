package com.example.data.di

import com.example.data.api.CoursesApi
import com.example.data.repository.CoursesRepositoryImpl
import com.example.domain.repository.CoursesRepository
import okhttp3.OkHttpClient
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {

    single {
        OkHttpClient.Builder()
            .build()
    }

    single<CoursesApi> {
        get<Retrofit>().create(CoursesApi::class.java)
    }

    single<CoursesRepository> {
        CoursesRepositoryImpl(
            api = get(),
            dao = get()

        )
    }
}

