package com.example.demo.service.auth

import org.springframework.stereotype.Component
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.userdetails.UserDetails
import io.jsonwebtoken.security.Keys
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import java.util.Date
import com.example.demo.repository.user.UserRepository


@Component
class JwtService(
    @Value("\${jwt.secret}") private val secret: String,
    @Value("\${jwt.expiration}") private val expiration: Long,
    private val userRepository: UserRepository
) {
    private val key = Keys.hmacShaKeyFor(secret.toByteArray())

    fun generateUserToken(username: String, role: String): String {
        return Jwts.builder()
            .setSubject(username)
            .claim("role", role) 
            .setIssuedAt(Date())
            .setExpiration(getExpiryDate(true))
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }


    fun generateRefreshToken(username: String): String {
        return Jwts.builder()
            .setSubject(username)
            .claim("role", "REFRESH")
            .setIssuedAt(Date())
            .setExpiration(getExpiryDate(false))
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }

    fun getExpiryDate(accessToken: Boolean): Date {
        val now = Date()
        return if (accessToken) {
            Date(now.time + expiration)       
        } else {
            Date(now.time + 10 * expiration)   
        }
    }

    fun isTokenValid(token: String, userDetails: UserDetails): Boolean {
        return try {
            val claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .body
    
            val expiration = claims.expiration
    
            userRepository.existsByUsername(userDetails.username) &&  
            expiration.after(Date())            
        } catch (e: Exception) {
            false // token invalid (signature sai, hết hạn, format sai...)
        }
    }
    

    fun getUsername(token: String): String? =
        Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).body.subject

    fun getRole(token: String): String =
        Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).body["role"] as String

    fun getAudience(token: String): String =
        Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).body.audience
}