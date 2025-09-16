package com.example.demo.entity.payment
import jakarta.persistence.*
import com.example.demo.entity.payment.Transaction

@Entity
@Table(name = "payment_methods")
data class PaymentMethod(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, unique = true)
    val name: String,

    @Column(columnDefinition = "text")
    val description: String? = null,

    @Column(nullable = false)
    val isActive: Boolean = true,

    // ========== RELATIONSHIPS ==========
    @OneToMany(mappedBy = "paymentMethod", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var transactions: MutableList<Transaction> = mutableListOf()
)
