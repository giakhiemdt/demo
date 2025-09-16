package com.example.demo.service.recipe

import org.springframework.stereotype.Service
import com.example.demo.repository.recipe.RecipeRepository
import com.example.demo.repository.recipe.RecipeIngredientRepository
import com.example.demo.repository.recipe.IngredientRepository
import com.example.demo.repository.recipe.CookingMethodRepository
import com.example.demo.entity.recipe.Recipe
import com.example.demo.entity.recipe.RecipeIngredient

@Service
class RecipeService(
    private val recipeRepository: RecipeRepository,
    private val recipeIngredientRepository: RecipeIngredientRepository,
    private val ingredientRepository: IngredientRepository,
    private val cookingMethodRepository: CookingMethodRepository
) {
    fun createRecipe(recipe: Recipe): Recipe {
        return recipeRepository.save(recipe)
    }

    fun getRecipe(id: Long): Recipe =
        recipeRepository.findById(id).orElseThrow { IllegalArgumentException("Recipe not found") }

    fun getAllRecipes(): List<Recipe> = recipeRepository.findAll()

    fun addIngredient(recipeId: Long, ingredientId: Long, quantity: Int, baseUnit: String, price: Int, cal: Int): RecipeIngredient {
        val recipe = getRecipe(recipeId)
        val ingredient = ingredientRepository.findById(ingredientId)
            .orElseThrow { IllegalArgumentException("Ingredient not found") }

        val recipeIngredient = RecipeIngredient(
            recipe = recipe,
            ingredient = ingredient,
            quantity = quantity,
            baseUnit = baseUnit,
            price = price,
            cal = cal
        )
        return recipeIngredientRepository.save(recipeIngredient)
    }

    fun deleteRecipe(id: Long) {
        recipeRepository.deleteById(id)
    }
}
