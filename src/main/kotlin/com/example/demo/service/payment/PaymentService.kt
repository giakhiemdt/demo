package com.example.demo.service.payment

import org.springframework.stereotype.Service
import com.example.demo.repository.payment.PaymentMethodRepository
import com.example.demo.repository.payment.TransactionRepository
import com.example.demo.entity.payment.PaymentMethod
import com.example.demo.entity.payment.Transaction

@Service
class PaymentService(
    private val paymentMethodRepository: PaymentMethodRepository,
    private val transactionRepository: TransactionRepository
) {
    fun getAllPaymentMethods(): List<PaymentMethod> = paymentMethodRepository.findAll()

    fun createPaymentMethod(name: String, description: String?, isActive: Boolean = true): PaymentMethod {
        return paymentMethodRepository.save(PaymentMethod(name = name, description = description, isActive = isActive))
    }

    fun recordTransaction(transaction: Transaction): Transaction = transactionRepository.save(transaction)

    fun getUserTransactions(userId: Long): List<Transaction> = transactionRepository.findByUserId(userId)
}
