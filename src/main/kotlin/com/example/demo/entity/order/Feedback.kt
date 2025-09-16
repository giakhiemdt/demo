package com.example.demo.entity.order

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.sql.Timestamp
import com.example.demo.entity.user.User
import com.example.demo.entity.order.Order

@Entity
@Table(name = "feedbacks")
data class Feedback(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    var order: Order,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,

    @Column(columnDefinition = "text")
    var feedback: String? = null,

    var rating: Int? = null,
    var reply: String? = null,

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    val createdAt: Timestamp? = null,

    var repliedAt: Timestamp? = null
)
