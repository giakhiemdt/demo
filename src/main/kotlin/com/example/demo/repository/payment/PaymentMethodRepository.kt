package com.example.demo.repository.payment

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.payment.PaymentMethod

@Repository
interface PaymentMethodRepository : JpaRepository<PaymentMethod, Long> {
    fun findByName(name: String): PaymentMethod?
    fun existsByName(name: String): Boolean
    fun findByIsActive(isActive: Boolean): List<PaymentMethod>
}
