package com.example.presentation.ui.favorite

import androidx.lifecycle.*
import com.example.domain.model.Course
import com.example.domain.repository.CoursesRepository
import com.example.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val repository: CoursesRepository,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _favoriteCourses = MutableLiveData<List<Course>>()
    val favoriteCourses: LiveData<List<Course>> = _favoriteCourses

    fun loadFavorites() {
        viewModelScope.launch {
            try {
                _favoriteCourses.value = repository.getFavoriteCourses()
            } catch (e: Exception) {
                // В случае ошибки показываем пустой список
                _favoriteCourses.value = emptyList()
            }
        }
    }

    fun toggleFavorite(courseId: String) {
        viewModelScope.launch {
            try {
                toggleFavoriteUseCase.execute(courseId, true) // true означает, что это избранный курс
                loadFavorites() // обновляем после клика
            } catch (e: Exception) {
                // В случае ошибки просто не обновляем список
            }
        }
    }
}
