package com.example.data.utils

import android.content.Context
import android.util.Log
import com.example.data.model.CoursesResponse
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.net.URL

object JsonDownloader {

    private const val TAG = "JsonDownloader"
    private const val FILE_NAME = "courses_downloaded.json"
    private const val DOWNLOAD_URL = "https://drive.usercontent.google.com/u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download"

    suspend fun downloadAndParse(context: Context): CoursesResponse = withContext(Dispatchers.IO) {
        try {
            downloadFromUrl(context)
        } catch (e: Exception) {
            Log.w(TAG, "Failed to download from URL: ${e.message}")
            // Возвращаем пустой список при ошибке
            CoursesResponse(emptyList())
        }
    }

    private suspend fun downloadFromUrl(context: Context): CoursesResponse = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, FILE_NAME)
        
        // Устанавливаем таймаут и другие параметры
        val connection = URL(DOWNLOAD_URL).openConnection()
        connection.connectTimeout = 10000 // 10 секунд
        connection.readTimeout = 15000 // 15 секунд
        
        connection.getInputStream().use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        
        val json = file.readText()
        if (json.isBlank()) {
            throw IOException("Downloaded file is empty")
        }
        
        Gson().fromJson(json, CoursesResponse::class.java)
    }
}