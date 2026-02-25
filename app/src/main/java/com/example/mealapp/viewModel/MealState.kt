package com.example.mealapp.viewModel

import com.example.mealapp.model.Meal

sealed class MealState {
    object Loading : MealState()
    data class Success(val meals: List<Meal>) : MealState()
    data class Error(val message: String) : MealState()
}