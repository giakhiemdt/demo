package com.example.demo.service

import org.springframework.stereotype.Service
import com.example.demo.repository.recipe.CookingMethodRepository
import com.example.demo.entity.recipe.CookingMethod

@Service
class CookingMethodService(
    private val cookingMethodRepository: CookingMethodRepository
) {
    fun createMethod(method: CookingMethod): CookingMethod = cookingMethodRepository.save(method)

    fun getAllMethods(): List<CookingMethod> = cookingMethodRepository.findAll()

    fun getMethod(id: Long): CookingMethod =
        cookingMethodRepository.findById(id).orElseThrow { IllegalArgumentException("Method not found") }

    fun deleteMethod(id: Long) = cookingMethodRepository.deleteById(id)
}
