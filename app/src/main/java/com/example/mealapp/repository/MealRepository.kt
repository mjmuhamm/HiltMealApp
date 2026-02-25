package com.example.mealapp.repository

import com.example.mealapp.api.MealApi
import com.example.mealapp.model.Meal
import com.example.mealapp.model.MealResponse
import com.example.mealapp.remote.RetrofitClient
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// manual constructor injection
// TODO: Hilt DI

//class MealRepository(private val mealApi: MealApi = RetrofitClient.api) {
@Singleton
class MealRepository @Inject constructor(private val api: MealApi) {
    suspend fun getMeals(): Result<List<Meal>> = withContext(Dispatchers.IO) {
        try {
            val response = api.searchMeals("a")
            val meals = response.meals
            Result.success(meals)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}