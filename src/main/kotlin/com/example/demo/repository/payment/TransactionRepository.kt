package com.example.demo.repository.payment

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.payment.Transaction
import com.example.demo.entity.payment.TransactionType

@Repository
interface TransactionRepository : JpaRepository<Transaction, Long> {
    fun findByOrderId(orderId: Long): List<Transaction>
    fun findByUserId(userId: Long): List<Transaction>
    fun findByPaymentMethodId(paymentMethodId: Long): List<Transaction>
    fun findByTransactionType(transactionType: TransactionType): List<Transaction>
}
