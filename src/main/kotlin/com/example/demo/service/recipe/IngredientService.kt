package com.example.demo.service.recipe

import org.springframework.stereotype.Service
import com.example.demo.repository.recipe.IngredientRepository
import com.example.demo.entity.recipe.Ingredient

@Service
class IngredientService(
    private val ingredientRepository: IngredientRepository
) {
    fun createIngredient(ingredient: Ingredient): Ingredient = ingredientRepository.save(ingredient)

    fun getAllIngredients(): List<Ingredient> = ingredientRepository.findAll()

    fun getIngredient(id: Long): Ingredient =
        ingredientRepository.findById(id).orElseThrow { IllegalArgumentException("Ingredient not found") }

    fun deleteIngredient(id: Long) = ingredientRepository.deleteById(id)
}
