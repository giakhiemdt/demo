package com.example.demo.entity.recipe

import jakarta.persistence.*
import com.example.demo.entity.recipe.Ingredient
import com.example.demo.entity.recipe.Nutrient

@Entity
@Table(name = "ingredient_nutrition")
data class IngredientNutrition(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id", nullable = false)
    var ingredient: Ingredient,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nutrient_id", nullable = false)
    var nutrient: Nutrient,

    @Column(nullable = false)
    val amount: Int
)
