package com.example.mealapp.viewModel

import com.example.mealapp.model.Meal
import com.example.mealapp.model.MealResponse

sealed class MealState {
    object Loading : MealState()
    data class Success(val meals: List<Meal>) : MealState()
    data class Error(val message: String) : MealState()
}