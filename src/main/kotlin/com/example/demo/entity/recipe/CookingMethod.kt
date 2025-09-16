package com.example.demo.entity.recipe

import jakarta.persistence.*
import com.example.demo.entity.recipe.RecipeIngredient
import com.example.demo.entity.recipe.CookingEffect

@Entity
@Table(name = "cooking_methods")
data class CookingMethod(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    @Column(columnDefinition = "text")
    val description: String? = null,

    @Column(nullable = false)
    val basePrice: Int = 0,

    // ========== RELATIONSHIPS ==========

    @OneToMany(mappedBy = "cookingMethod", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var recipeIngredients: MutableList<RecipeIngredient> = mutableListOf(),

    @OneToMany(mappedBy = "method", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var effects: MutableList<CookingEffect> = mutableListOf()
)
