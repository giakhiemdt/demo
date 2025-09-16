package com.example.demo.entity.user

import com.example.demo.entity.user.User
import jakarta.persistence.GenerationType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table

@Entity
@Table(name = "user_contact")
data class UserContact(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,

    @Column(nullable = true)
    var fullname: String,
    
    @Column(nullable = true)
    var phone: String,

    @Column(nullable = true)
    var address: String,

    @Column(nullable = true)
    var location: String,

    @Column(nullable = false)
    var isDefault: Boolean = false
)
