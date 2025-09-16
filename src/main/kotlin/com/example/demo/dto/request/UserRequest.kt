package com.example.demo.dto.request

import com.example.demo.enum.Role

data class CreateUserRequest (
    val username: String,
    val email: String,
    val password: String,
    val verifyEmail: Boolean,
    val role: Role,
    val isActive: Boolean,
)


data class UpdateUserRequest (
    val email: String,
    val verifyEmail: Boolean,
    val role: Role,
    val isActive: Boolean,
)