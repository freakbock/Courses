package com.example.data.datasource

import com.example.database.dao.CourseDao
import com.example.database.entity.FavoriteCourseEntity

class CoursesDbDataSource(
    private val dao: CourseDao
) {
    suspend fun getAllFavorites(): List<String> {
        return dao.getAllFavorites().map { it.courseId }
    }

    suspend fun addFavorite(courseId: String) {
        dao.insert(FavoriteCourseEntity(courseId))
    }

    suspend fun removeFavorite(courseId: String) {
        dao.remove(courseId)
    }

    suspend fun isFavorite(courseId: String): Boolean {
        return dao.exists(courseId)
    }
}
