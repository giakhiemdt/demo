package com.example.demo.repository.user

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.user.UserSession

@Repository
interface UserSessionRepository : JpaRepository<UserSession, Long> {
    fun findBySessionToken(sessionToken: String): UserSession?
    fun findByUserId(userId: Long): List<UserSession>
}