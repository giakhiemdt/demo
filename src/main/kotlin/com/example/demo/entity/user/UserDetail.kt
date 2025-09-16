package com.example.demo.entity.user

import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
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
import java.time.LocalDate
import com.example.demo.entity.user.User

@Entity
@Table(name = "user_details")
data class UserDetail(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    val user: User,

    @Column(nullable = true)
    var firstName: String? = null,

    @Column(nullable = true)
    var lastName: String? = null,

    @Column(nullable = true)
    var birthDay: LocalDate? = null,

    @Column(columnDefinition = "JSON", nullable = true)
    var preferences: String? = null
)
