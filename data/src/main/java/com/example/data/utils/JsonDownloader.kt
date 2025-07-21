package com.example.data.utils

import android.content.Context
import com.example.data.model.CoursesResponse
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL

object JsonDownloader {

    private const val FILE_NAME = "courses_downloaded.json"
    private const val DOWNLOAD_URL = "https://drive.usercontent.google.com/u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download"

    suspend fun downloadAndParse(context: Context): CoursesResponse = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, FILE_NAME)
        URL(DOWNLOAD_URL).openStream().use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        val json = file.readText()
        Gson().fromJson(json, CoursesResponse::class.java)
    }
}