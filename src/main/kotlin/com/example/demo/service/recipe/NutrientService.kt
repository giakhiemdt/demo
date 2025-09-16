package com.example.demo.service.recipe

import org.springframework.stereotype.Service
import com.example.demo.repository.recipe.NutrientRepository
import com.example.demo.entity.recipe.Nutrient

@Service
class NutrientService(
    private val nutrientRepository: NutrientRepository
) {
    fun createNutrient(nutrient: Nutrient): Nutrient = nutrientRepository.save(nutrient)

    fun getAllNutrients(): List<Nutrient> = nutrientRepository.findAll()

    fun getNutrient(id: Long): Nutrient =
        nutrientRepository.findById(id).orElseThrow { IllegalArgumentException("Nutrient not found") }

    fun deleteNutrient(id: Long) = nutrientRepository.deleteById(id)
}
