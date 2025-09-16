package com.example.demo.dto.response

import com.example.demo.enum.Role

data class UserResponse (
    val id: Long,
    val username: String,
    val email: String,
    val roles: Role,
    val createdAt: String,
    val updatedAt: String,
    val isActive: Boolean
)