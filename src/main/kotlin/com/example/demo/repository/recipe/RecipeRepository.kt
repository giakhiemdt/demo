package com.example.demo.repository.recipe

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.recipe.Recipe

@Repository
interface RecipeRepository : JpaRepository<Recipe, Long> {
    fun findByName(name: String): Recipe?
    fun existsByName(name: String): Boolean
}
