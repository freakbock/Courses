package com.example.data.api

import android.content.Context
import com.example.data.model.CoursesResponse
import com.example.data.utils.JsonDownloader

class JsonCoursesApi(private val context: Context) : CoursesApi {
    override suspend fun getCourses(url: String): CoursesResponse {
        return JsonDownloader.downloadAndParse(context)
    }
}
