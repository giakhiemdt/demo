package com.example.demo.repository.user

import com.example.demo.entity.user.Jwt
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.user.User

@Repository
interface JwtRepository : JpaRepository<Jwt, Long> {

    fun findByRefreshToken(refreshToken: String): Jwt?

    fun existsByRefreshToken(refreshToken: String): Boolean

    fun deleteByRefreshToken(refreshToken: String): Long

    fun findAllByUser(user: User): List<Jwt>
}
