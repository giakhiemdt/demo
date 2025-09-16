package com.example.demo.entity.recipe

import jakarta.persistence.*
import com.example.demo.entity.recipe.CookingMethod
import com.example.demo.entity.recipe.Nutrient
import com.example.demo.enum.EffectType

@Entity
@Table(name = "cooking_effects")
data class CookingEffect(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "method_id", nullable = false)
    var method: CookingMethod,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nutrient_id", nullable = false)
    var nutrient: Nutrient,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var effectType: EffectType,

    @Column(nullable = false)
    var value: Int
)


