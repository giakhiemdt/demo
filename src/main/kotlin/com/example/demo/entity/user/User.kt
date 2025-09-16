package com.example.demo.entity.user;

import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.GenerationType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Enumerated
import jakarta.persistence.EnumType
import jakarta.persistence.Column
import jakarta.persistence.OneToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.CascadeType
import jakarta.persistence.FetchType

import com.example.demo.enum.Role
import com.example.demo.entity.user.UserDetail
import com.example.demo.entity.user.UserSession
import com.example.demo.entity.user.EmailToken
import com.example.demo.entity.user.Jwt
import com.example.demo.entity.user.UserContact
import com.example.demo.entity.order.Order
import com.example.demo.entity.order.Feedback
import com.example.demo.entity.payment.Transaction
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.sql.Timestamp


@Entity
@Table(name = "users")
data class User(
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, unique = true)
    val username: String,

    @Column(nullable = false, unique = true)
    var email: String,

    @Column(nullable = false)
    var password: String,

    @Column(nullable = false)
    var verifyEmail: Boolean = false,

    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    val createdAt: Timestamp? = null,

    @UpdateTimestamp
    @Column(nullable = false)
    var updatedAt: Timestamp? = null,

    @Enumerated(EnumType.STRING)
    var role: Role = Role.USER,

    @Column(nullable = false)
    var isActive: Boolean = true,

    // =================== RELATIONSHIPS ===================

    // 1-1 với UserDetail
    @OneToOne(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var userDetail: UserDetail? = null,

    // 1-n với UserSession
    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var sessions: MutableList<UserSession> = mutableListOf(),

    // 1-n với EmailToken
    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var emailTokens: MutableList<EmailToken> = mutableListOf(),

    // 1-n với Jwt
    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var jwts: MutableList<Jwt> = mutableListOf(),

    @OneToOne(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var userContact: UserContact? = null,

    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    var orders: MutableList<Order> = mutableListOf(),

    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var feedbacks: MutableList<Feedback> = mutableListOf(),

    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    var transactions: MutableList<Transaction> = mutableListOf()
)