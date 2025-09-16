package com.example.demo.repository.order

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.order.OrderItem
import com.example.demo.enum.ItemType

@Repository
interface OrderItemRepository : JpaRepository<OrderItem, Long> {
    fun findByOrderId(orderId: Long): List<OrderItem>
    fun findByRecipeId(recipeId: Long): List<OrderItem>
    fun findByItemType(itemType: ItemType): List<OrderItem>
}
