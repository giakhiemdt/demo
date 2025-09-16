package com.example.demo.service.auth

import org.springframework.stereotype.Service
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.mail.javamail.MimeMessageHelper
import com.example.demo.repository.user.UserRepository
import com.example.demo.repository.user.JwtRepository
import com.example.demo.repository.user.EmailRepository
import com.example.demo.repository.user.UserDetailRepository
import com.example.demo.dto.request.RegisterRequest 
import com.example.demo.dto.request.LoginRequest
import com.example.demo.dto.response.TokenResponse
import com.example.demo.dto.request.TokenRefreshRequest
import com.example.demo.entity.user.User;
import com.example.demo.entity.user.Jwt
import com.example.demo.entity.user.EmailToken
import com.example.demo.entity.user.UserDetail
import com.example.demo.service.auth.JwtService
import com.example.demo.enum.Mail
import java.util.UUID
import java.util.Date

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val jwtRepository: JwtRepository,
    private val emailRepository: EmailRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val mailSender: JavaMailSender,
    private val userDetailRepository: UserDetailRepository
) {

    fun register(req: RegisterRequest) {
        if (userRepository.existsByUsername(req.username)) {
            throw IllegalArgumentException("Username already exists")
        }
        if (userRepository.existsByEmail(req.email)) {
            throw IllegalArgumentException("Email already exists")
        }

        val user = userRepository.save(User( // Tạo user nè
            username = req.username,
            email = req.email,
            password = passwordEncoder.encode(req.password),
        ))

        userDetailRepository.save(UserDetail( // Tạo luôn bảng user detail cho account
            user = user
        ))

        val token = UUID.randomUUID().toString()
        val expiryDate = Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000) 

        emailRepository.save(
                EmailToken(
                    type = Mail.EMAIL_VERIFY,
                    token = token,
                    user = user,
                    expiryDate = expiryDate
                )
            )

        val subject = "Please verify your email"
        val verificationUrl = "http://localhost:8080/api/verify?token=$token"
        val message = """
            Hi,
            
            Please verify your email by clicking the link below:
            $verificationUrl
            
            This link will expire in 24 hours.
        """.trimIndent()

        sendEmail(user.email, subject, message)

    }

    fun login(req: LoginRequest): TokenResponse {
        val user = userRepository.findByUsername(req.username)
            ?: throw IllegalArgumentException("Invalid username or password")
    
        if (!user.verifyEmail) throw IllegalArgumentException("Please verify your email first!")

        if (!passwordEncoder.matches(req.password, user.password)) throw IllegalArgumentException("Invalid username or password")
    
        if (!user.isActive) throw IllegalArgumentException("Your account was looked!")

        val accessToken = jwtService.generateUserToken(user.username, user.role.name)
        val refreshToken = jwtService.generateRefreshToken(user.username)
        val exprireAt = jwtService.getExpiryDate(false)

        jwtRepository.save(Jwt(
            user = user,
            refreshToken = refreshToken,
            exprireAt = exprireAt
        ))

        return TokenResponse(
            accessToken = accessToken,
            refreshToken = refreshToken
        )
    }

    private fun sendEmail(to: String, subject: String, content: String) {
        val mimeMessage = mailSender.createMimeMessage()
        val helper = MimeMessageHelper(mimeMessage, true)
        helper.setTo(to)
        helper.setSubject(subject)
        helper.setText(content, false)
        mailSender.send(mimeMessage)
    }

    fun verifyEmail(token: String) {
        val emailToken = emailRepository.findByTokenAndType(token, Mail.EMAIL_VERIFY)
            ?: throw IllegalArgumentException("Incorrect email!")
        
        emailToken.user.verifyEmail = true
        userRepository.save(emailToken.user)
    }

    fun changePassword(oldPassword: String, newPassword: String) {
        val authentication = SecurityContextHolder.getContext().authentication
        val username = authentication.name   
        val user = userRepository.findByUsername(username)
            ?: throw IllegalArgumentException("Invalid username or password")
        
        if (!passwordEncoder.matches(oldPassword, user.password)) throw IllegalArgumentException("Invalid password")
            
        user.password = passwordEncoder.encode(newPassword);
        userRepository.save(user)
    }

    fun forgotPassword(email: String) {
        val token = UUID.randomUUID().toString()
        val expiryDate = Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000) 
        val user = userRepository.findByEmail(email) ?: throw IllegalArgumentException("Invalid username or password")

        emailRepository.save(
                EmailToken(
                    type = Mail.RESET_PASSWORD,
                    token = token,
                    user = user,
                    expiryDate = expiryDate
                )
            )

        val subject = "Reset your password"
        val resetUrl = "http://localhost:8080/api/reset-password?token=$token"
        val message = """
            Hi,
            
            You requested to reset your password.
            Please click the link below to reset it:
            $resetUrl
            
            This link will expire in 24 hours.
        """.trimIndent()

        sendEmail(user.email, subject, message)

    }

    fun resetPassword(token: String, newPassword: String) {
        val emailToken = emailRepository.findByTokenAndType(token, Mail.RESET_PASSWORD)
            ?: throw IllegalArgumentException("Incorrect email!")
        
        emailToken.user.password = passwordEncoder.encode(newPassword)
        userRepository.save(emailToken.user)
    }

    fun refreshToken(req: TokenRefreshRequest): TokenResponse {
        System.out.println("Refresh token: ${req.refreshToken}")
        val existingJwt = jwtRepository.findByRefreshToken(req.refreshToken)
            ?: throw IllegalArgumentException("Invalid refresh token")

        if (existingJwt.exprireAt.before(Date())) {
            jwtRepository.delete(existingJwt)
            throw IllegalArgumentException("Refresh token has expired. Please login again.")
        }

        val user = userRepository.findById(existingJwt.user.id)
            .orElseThrow { IllegalArgumentException("User not found") }

        val newAccessToken = jwtService.generateUserToken(user.username, user.role.name)
        val newRefreshToken = jwtService.generateRefreshToken(user.username)
        val newExpiryAt = jwtService.getExpiryDate(false)

        existingJwt.refreshToken = newRefreshToken
        existingJwt.exprireAt = newExpiryAt
        jwtRepository.save(existingJwt)

        return TokenResponse(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken
        )
    }


}
