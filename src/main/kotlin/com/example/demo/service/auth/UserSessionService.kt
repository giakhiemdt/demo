package com.example.demo.service.auth

import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID
import com.example.demo.repository.user.UserRepository
import com.example.demo.repository.user.UserSessionRepository
import com.example.demo.entity.user.UserSession

@Service
class UserSessionService(
    private val userRepository: UserRepository,
    private val userSessionRepository: UserSessionRepository
) {
    fun createSession(userId: Long, deviceInfo: String?): UserSession {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("User not found") }

        val session = UserSession(
            user = user,
            sessionToken = UUID.randomUUID().toString(),
            expiresAt = LocalDateTime.now().plusDays(7),
            deviceInfo = deviceInfo,
            lastActivity = LocalDateTime.now()
        )

        return userSessionRepository.save(session)
    }

    fun getSessions(userId: Long): List<UserSession> {
        return userSessionRepository.findByUserId(userId)
    }

    fun validateSession(sessionToken: String): Boolean {
        val session = userSessionRepository.findBySessionToken(sessionToken) ?: return false
        if (session.expiresAt.isBefore(LocalDateTime.now())) {
            userSessionRepository.delete(session)
            return false
        }
        return true
    }

    fun refreshSession(sessionToken: String): UserSession {
        val session = userSessionRepository.findBySessionToken(sessionToken)
            ?: throw IllegalArgumentException("Session not found")

        val refreshed = session.copy(
            expiresAt = LocalDateTime.now().plusDays(7),
            lastActivity = LocalDateTime.now()
        )

        return userSessionRepository.save(refreshed)
    }

    fun deleteSession(sessionToken: String) {
        val session = userSessionRepository.findBySessionToken(sessionToken)
            ?: throw IllegalArgumentException("Session not found")
        userSessionRepository.delete(session)
    }

    fun deleteAllSessions(userId: Long) {
        val sessions = userSessionRepository.findByUserId(userId)
        userSessionRepository.deleteAll(sessions)
    }
}
