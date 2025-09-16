package com.example.demo.entity.user

import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.GenerationType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Column
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.util.Date
import com.example.demo.enum.Mail
import com.example.demo.entity.user.User

@Entity
@Table(name = "email_tokens")
data class EmailToken(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val type: Mail = Mail.EMAIL_VERIFY,

    @Column(nullable = false, unique = true)
    val token: String,

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    val user: User,

    @Column(nullable = false)
    val expiryDate: Date
)
