package com.example.demo.repository.recipe

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.recipe.IngredientNutrition

@Repository
interface IngredientNutritionRepository : JpaRepository<IngredientNutrition, Long> {
    fun findByIngredientId(ingredientId: Long): List<IngredientNutrition>
    fun findByNutrientId(nutrientId: Long): List<IngredientNutrition>
}
