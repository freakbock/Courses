package com.example.data.di

import com.example.data.api.CoursesApi
import com.example.data.api.JsonCoursesApi
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val networkModule = module {
    single<CoursesApi> {
        JsonCoursesApi(androidContext())
//        Retrofit.Builder()
//            .baseUrl("http://10.0.2.2:5000/")
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//            .create(CoursesApi::class.java)
    }
}

