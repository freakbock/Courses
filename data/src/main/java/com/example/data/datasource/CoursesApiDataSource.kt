package com.example.data.datasource

import com.example.data.api.CoursesApi
import com.example.data.model.CoursesResponse

class CoursesApiDataSource(
    private val api: CoursesApi
) {
    suspend fun getCourses(): CoursesResponse {
        return api.getCourses("courses")
    }
}
