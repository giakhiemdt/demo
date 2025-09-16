package com.example.demo.repository.recipe

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.recipe.RecipeIngredient

@Repository
interface RecipeIngredientRepository : JpaRepository<RecipeIngredient, Long> {
    fun findByRecipeId(recipeId: Long): List<RecipeIngredient>
    fun findByIngredientId(ingredientId: Long): List<RecipeIngredient>
}
