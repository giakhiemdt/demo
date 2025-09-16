package com.example.demo.repository.order

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.order.OrderStatusHistory

@Repository
interface OrderStatusHistoryRepository : JpaRepository<OrderStatusHistory, Long> {
    fun findByOrderId(orderId: Long): List<OrderStatusHistory>
}
