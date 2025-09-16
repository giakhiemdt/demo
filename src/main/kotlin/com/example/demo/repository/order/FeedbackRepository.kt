package com.example.demo.repository.order

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.order.Feedback

@Repository
interface FeedbackRepository : JpaRepository<Feedback, Long> {
    fun findByOrderId(orderId: Long): List<Feedback>
    fun findByUserId(userId: Long): List<Feedback>
}
