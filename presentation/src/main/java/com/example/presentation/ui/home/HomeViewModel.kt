// presentation/ui/home/HomeViewModel.kt
package com.example.presentation.ui.home

import androidx.lifecycle.*
import com.example.domain.model.Course
import com.example.domain.usecase.GetCoursesUseCase
import com.example.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _courses = MutableLiveData<List<Course>>()
    val courses: LiveData<List<Course>> = _courses

    private var currentCourses: List<Course> = emptyList()

    fun sortByPublishDateDesc() {
        val sorted = currentCourses.sortedByDescending { it.publishDate }
        _courses.value = sorted
    }

    fun toggleFavorite(courseId: String) {
        viewModelScope.launch {
            val currentList = _courses.value.orEmpty().toMutableList()
            val index = currentList.indexOfFirst { it.id == courseId }
            if (index != -1) {
                val course = currentList[index]
                val isFavorite = course.hasLike

                toggleFavoriteUseCase.execute(courseId, isFavorite)

                currentList[index] = course.copy(hasLike = !isFavorite)
                _courses.value = currentList
            }
        }
    }

    fun loadCourses() {
        viewModelScope.launch {
            try {
                val loaded = getCoursesUseCase()
                currentCourses = loaded
                _courses.value = loaded
            } catch (e: Exception) {
                // В случае ошибки показываем пустой список
                _courses.value = emptyList()
            }
        }
    }

}

