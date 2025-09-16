package com.example.demo.entity.recipe

import jakarta.persistence.*
import com.example.demo.entity.recipe.Recipe
import com.example.demo.entity.recipe.Ingredient
import com.example.demo.entity.recipe.CookingMethod

@Entity
@Table(name = "recipe_ingredients")
data class RecipeIngredient(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipe_id", nullable = false)
    var recipe: Recipe,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id", nullable = false)
    var ingredient: Ingredient,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cooking_method_id", nullable = true)
    var cookingMethod: CookingMethod? = null,

    @Column(nullable = false)
    val quantity: Int, // ví dụ: 150g

    @Column(nullable = false)
    val baseUnit: String, // ví dụ: g, ml

    @Column(nullable = false)
    val price: Int,

    @Column(nullable = false)
    val cal: Int,

    @Column(columnDefinition = "JSON")
    val itemSnapshot: String? = null
)
