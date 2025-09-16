package com.example.demo.entity.recipe

import jakarta.persistence.*
import com.example.demo.entity.recipe.RecipeIngredient
import com.example.demo.entity.recipe.IngredientNutrition

@Entity
@Table(name = "ingredients")
data class Ingredient(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    @Column(nullable = false)
    val baseUnit: String, // ví dụ: g, cái, ml

    @Column(nullable = false)
    val baseQuantity: Int, // ví dụ: 100g

    @Column(nullable = false)
    val basePrice: Int, // giá tiền cho baseQuantity

    // ========== RELATIONSHIPS ==========

    @OneToMany(mappedBy = "ingredient", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var recipeIngredients: MutableList<RecipeIngredient> = mutableListOf(),

    @OneToMany(mappedBy = "ingredient", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var nutrition: MutableList<IngredientNutrition> = mutableListOf()
)
