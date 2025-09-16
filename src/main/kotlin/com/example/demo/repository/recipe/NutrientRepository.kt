package com.example.demo.repository.recipe

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.recipe.Nutrient

@Repository
interface NutrientRepository : JpaRepository<Nutrient, Long> {
    fun findByName(name: String): Nutrient?
    fun existsByName(name: String): Boolean
}
