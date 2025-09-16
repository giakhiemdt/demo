package com.example.demo.entity.recipe

import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.GenerationType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Enumerated
import jakarta.persistence.EnumType
import jakarta.persistence.Column
import jakarta.persistence.OneToMany
import jakarta.persistence.CascadeType
import jakarta.persistence.FetchType
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.sql.Timestamp
import com.example.demo.enum.OrderStatus
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn
import com.example.demo.entity.order.OrderItem
import com.example.demo.entity.user.User
import com.example.demo.entity.recipe.RecipeIngredient

@Entity
@Table(name = "recipes")
data class Recipe(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    @Column(columnDefinition = "text")
    val description: String? = null,

    @Column(nullable = false)
    val isCustomizable: Boolean = false,

    @Column(nullable = false)
    val basePrice: Int,

    @Column(nullable = false)
    val baseCal: Int,

    @Column(columnDefinition = "JSON")
    val ingredientSnapshot: String? = null,

    // ========== RELATIONSHIPS ==========

    @OneToMany(mappedBy = "recipe", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var recipeIngredients: MutableList<RecipeIngredient> = mutableListOf(),

    @OneToMany(mappedBy = "recipe", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var orderItems: MutableList<OrderItem> = mutableListOf()
)
