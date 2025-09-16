package com.example.demo.entity.order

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
import java.sql.Timestamp
import com.example.demo.enum.OrderStatus
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn
import com.example.demo.enum.ItemType
import org.hibernate.annotations.CreationTimestamp
import com.example.demo.entity.recipe.Recipe

@Entity
@Table(name = "order_items")
data class OrderItem(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    var order: Order,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipe_id")
    var recipe: Recipe? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var itemType: ItemType,

    @Column(nullable = false)
    var quantity: Int,

    @Column(columnDefinition = "JSON")
    var recipeSnapshot: String? = null,

    @Column(nullable = false)
    var lineTotalPrice: Int,

    @Column(nullable = false)
    var lineTotalCal: Int,

    var note: String? = null,

    @CreationTimestamp
    @Column(updatable = false)
    val createdAt: Timestamp? = null
)
