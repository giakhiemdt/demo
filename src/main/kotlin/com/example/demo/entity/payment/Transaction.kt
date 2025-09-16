package com.example.demo.entity.payment
import com.example.demo.entity.order.Order
import com.example.demo.entity.user.User
import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.sql.Timestamp

@Entity
@Table(name = "transactions")
data class Transaction(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    var order: Order,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_method_id", nullable = false)
    var paymentMethod: PaymentMethod,

    @Column(nullable = false)
    val price: Int,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var transactionType: TransactionType,

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    val createdAt: Timestamp? = null
)

enum class TransactionType {
    PAID, REFUND
}
