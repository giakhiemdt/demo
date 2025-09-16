package com.example.demo.controller

import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.http.ResponseEntity
import com.example.demo.service.AuthService
import com.example.demo.dto.request.RegisterRequest
import com.example.demo.dto.request.LoginRequest
import com.example.demo.dto.request.ChangePasswordRequest
import com.example.demo.dto.request.ForgotPasswordRequest
import com.example.demo.dto.request.ResetPasswordRequest
import com.example.demo.dto.request.TokenRefreshRequest
import com.example.demo.dto.response.TokenResponse
import com.example.demo.dto.ResponseModel


@RestController
@RequestMapping("/api/auth/")
class AuthController(private val authService: AuthService) {

    @PostMapping("/register")
    fun register(@RequestBody req: RegisterRequest): ResponseModel {
        authService.register(req)
        return ResponseModel.success(null, "Register successfully!")
    }

    @PostMapping("/login")
    fun login(@RequestBody req: LoginRequest): ResponseModel {
        val tokenResponse = authService.login(req)
        return ResponseModel.success(tokenResponse, "Login successfully!")
    }

    @GetMapping("/verify")
    fun verifyEmail(@RequestParam token: String): ResponseModel {
        authService.verifyEmail(token);
        return ResponseModel.success(null, "Email verified successfully!")
    }

    @PutMapping("/change-password")
    fun changePassword(@RequestBody req: ChangePasswordRequest): ResponseModel {
        authService.changePassword(req.oldPassword, req.newPassword)
        return ResponseModel.success(null, "Password updated successfully")
    }

    @PostMapping("/forgot-password")
    fun forgotPassword(@RequestBody req: ForgotPasswordRequest): ResponseModel {
        authService.forgotPassword(req.email)
        return ResponseModel.success(null, "Email send successfully")
    }

    @PutMapping("/reset-password")
    fun changePassword(@RequestBody req: ResetPasswordRequest): ResponseModel {
        authService.resetPassword(req.token, req.newPassword)
        return ResponseModel.success(null, "Password updated successfully")
    }

    @PostMapping("/refresh-token")
    fun refreshToken(@RequestBody req: TokenRefreshRequest): ResponseModel {
        val newToken = authService.refreshToken(req)
        return ResponseModel.success(newToken, "Token refreshed successfully")
    }
    
}

