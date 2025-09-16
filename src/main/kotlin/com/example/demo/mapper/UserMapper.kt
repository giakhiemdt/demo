package com.example.demo.mapper

import com.example.demo.dto.response.UserResponse
import com.example.demo.entity.user.User
import org.springframework.stereotype.Component
import java.time.format.DateTimeFormatter

@Component
class UserMapper {

    private val formatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    fun toResponse(user: User): UserResponse {
        return UserResponse(
            id = user.id,
            username = user.username,
            email = user.email,
            roles = user.role,
            createdAt = user.createdAt?.toLocalDateTime()?.format(formatter) ?: "",
            updatedAt = user.updatedAt?.toLocalDateTime()?.format(formatter) ?: "",
            isActive = user.isActive
        )
    }

    fun toResponseList(users: List<User>): List<UserResponse> {
        return users.map { toResponse(it) }
    }
}
