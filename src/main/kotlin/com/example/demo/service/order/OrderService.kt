package com.example.demo.service.order

import org.springframework.stereotype.Service
import com.example.demo.repository.order.OrderRepository
import com.example.demo.repository.order.OrderItemRepository
import com.example.demo.repository.order.OrderStatusHistoryRepository
import com.example.demo.entity.order.Order
import com.example.demo.entity.order.OrderItem
import com.example.demo.enum.OrderStatus

@Service
class OrderService(
    private val orderRepository: OrderRepository,
    private val orderItemRepository: OrderItemRepository,
    private val orderStatusHistoryRepository: OrderStatusHistoryRepository
) {
    fun createOrder(order: Order): Order = orderRepository.save(order)

    fun addOrderItem(orderId: Long, item: OrderItem): OrderItem {
        val order = orderRepository.findById(orderId).orElseThrow { IllegalArgumentException("Order not found") }
        item.order = order
        return orderItemRepository.save(item)
    }

    fun updateStatus(orderId: Long, newStatus: OrderStatus) {
        val order = orderRepository.findById(orderId).orElseThrow { IllegalArgumentException("Order not found") }
        order.status = newStatus
        orderRepository.save(order)
    }

    fun getUserOrders(userId: Long): List<Order> = orderRepository.findByUserId(userId)
}
