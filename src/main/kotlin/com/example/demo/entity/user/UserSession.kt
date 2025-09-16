package com.example.demo.entity.user

import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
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
import java.time.LocalDateTime
import com.example.demo.entity.user.User

@Entity
@Table(name = "user_sessions")
data class UserSession(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,

    @Column(nullable = false, unique = true)
    val sessionToken: String,

    @Column(nullable = false)
    val expiresAt: LocalDateTime,

    @Column(columnDefinition = "JSON")
    val deviceInfo: String? = null,

    @Column(nullable = false)
    val lastActivity: LocalDateTime
)
