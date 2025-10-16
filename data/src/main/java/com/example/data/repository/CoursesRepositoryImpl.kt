package com.example.data.repository

import com.example.data.datasource.CoursesApiDataSource
import com.example.data.datasource.CoursesDbDataSource
import com.example.data.mappers.CourseMapper
import com.example.domain.model.Course
import com.example.domain.repository.CoursesRepository

class CoursesRepositoryImpl(
    private val apiDataSource: CoursesApiDataSource,
    private val dbDataSource: CoursesDbDataSource
) : CoursesRepository {

    override suspend fun getCourses(): List<Course> {
        val response = apiDataSource.getCourses()
        val favoriteIds = dbDataSource.getAllFavorites()
        
        return response.courses.map { dto ->
            val course = CourseMapper.fromDto(dto)
            course.copy(hasLike = favoriteIds.contains(course.id))
        }
    }

    override suspend fun addFavorite(id: String) {
        dbDataSource.addFavorite(id)
    }

    override suspend fun removeFavorite(id: String) {
        dbDataSource.removeFavorite(id)
    }

    override suspend fun getFavoriteCourses(): List<Course> {
        val favorites = dbDataSource.getAllFavorites()
        val response = apiDataSource.getCourses()

        return response.courses
            .filter { favorites.contains(it.id) }
            .map { dto -> CourseMapper.fromDto(dto).copy(hasLike = true) }
    }
}