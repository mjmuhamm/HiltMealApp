package com.example.mealapp.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealapp.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

// manual constructor injection
// TODO: Hilt DI

//class MealViewModel(private val repository: MealRepository = MealRepository()) : ViewModel() {

@HiltViewModel
class MealViewModel @Inject constructor(private val repository: MealRepository) : ViewModel() {
    private val _mealState = MutableLiveData<MealState>(MealState.Loading)
    val mealState: LiveData<MealState> = _mealState

    // 2 ways
    // LaunchedEffect
    //init

    init {
        fetchMeals()
    }

    private fun fetchMeals() {
        viewModelScope.launch {
            _mealState.value = MealState.Loading
            val result = repository.getMeals()
            _mealState.value = if (result.isSuccess) {
                val meals = result.getOrNull()
                if (meals != null) {
                    MealState.Success(meals.meals)
                } else {
                    MealState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
                }
            } else {
                MealState.Error(result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }
}