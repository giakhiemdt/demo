package com.example.demo.repository.recipe

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.recipe.CookingEffect

@Repository
interface CookingEffectRepository : JpaRepository<CookingEffect, Long> {
    fun findByMethodId(methodId: Long): List<CookingEffect>
    fun findByNutrientId(nutrientId: Long): List<CookingEffect>
}
