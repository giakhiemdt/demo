package com.example.demo.entity.order

import jakarta.persistence.*
import java.util.*
import com.example.demo.entity.order.Order
import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.GenerationType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Column
import jakarta.persistence.ManyToOne
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import java.util.Date
import org.hibernate.annotations.CreationTimestamp

@Entity
@Table(name = "order_status_history")
data class OrderStatusHistory(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    var order: Order,

    @Column(nullable = false)
    var status: String,

    @CreationTimestamp
    @Column(nullable = false)
    var changeAt: Date,

    @Column(nullable = false)
    var changeBy: Date,

    var note: String? = null
)
