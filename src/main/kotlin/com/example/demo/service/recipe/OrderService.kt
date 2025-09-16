package com.example.demo.service

import org.springframework.stereotype.Service
import com.example.demo.repository.order.OrderRepository
import com.example.demo.entity.order.Order
import com.example.demo.enum.OrderStatus

@Service
class OrderService(
    private val orderRepository: OrderRepository
) {
    fun createOrder(order: Order): Order = orderRepository.save(order)

    fun getOrder(id: Long): Order =
        orderRepository.findById(id).orElseThrow { IllegalArgumentException("Order not found") }

    fun getUserOrders(userId: Long): List<Order> = orderRepository.findByUserId(userId)

    fun updateStatus(orderId: Long, status: OrderStatus): Order {
        val order = getOrder(orderId)
        order.status = status
        return orderRepository.save(order)
    }
}
