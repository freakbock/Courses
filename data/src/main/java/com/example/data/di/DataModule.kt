package com.example.data.di

import com.example.data.datasource.CoursesApiDataSource
import com.example.data.datasource.CoursesDbDataSource
import com.example.data.repository.CoursesRepositoryImpl
import com.example.domain.repository.CoursesRepository
import org.koin.dsl.module

val dataModule = module {
    single { CoursesApiDataSource(get()) }
    single { CoursesDbDataSource(get()) }
    
    single<CoursesRepository> {
        CoursesRepositoryImpl(
            apiDataSource = get(),
            dbDataSource = get()
        )
    }
}

