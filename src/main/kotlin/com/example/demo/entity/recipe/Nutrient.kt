package com.example.demo.entity.recipe
import jakarta.persistence.*
import com.example.demo.entity.recipe.IngredientNutrition
import com.example.demo.entity.recipe.CookingEffect

@Entity
@Table(name = "nutrients")
data class Nutrient(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, unique = true)
    val name: String,

    @Column(nullable = false)
    val baseUnit: String, // ví dụ: mg, kcal

    // ========== RELATIONSHIPS ==========
    @OneToMany(mappedBy = "nutrient", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var ingredientNutrition: MutableList<IngredientNutrition> = mutableListOf(),

    @OneToMany(mappedBy = "nutrient", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var cookingEffects: MutableList<CookingEffect> = mutableListOf()
)
