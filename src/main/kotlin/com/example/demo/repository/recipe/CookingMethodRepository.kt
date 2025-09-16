package com.example.demo.repository.recipe

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.recipe.CookingMethod

@Repository
interface CookingMethodRepository : JpaRepository<CookingMethod, Long> {
    fun findByName(name: String): CookingMethod?
    fun existsByName(name: String): Boolean
}
