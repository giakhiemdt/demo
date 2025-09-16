package com.example.demo.service.user

import org.springframework.stereotype.Service
import com.example.demo.repository.user.UserRepository
import com.example.demo.mapper.UserMapper
import com.example.demo.dto.response.UserResponse
import com.example.demo.enum.Role
import com.example.demo.entity.user.User

@Service
class UserService(
    val userRepository: UserRepository,
    val userMapper: UserMapper
) {

    fun getUser(id: Long): UserResponse {
        val user = userRepository.findById(id).orElseThrow { IllegalArgumentException("User not found") }
        return userMapper.toResponse(user)
    }

    fun getAllUsers(): List<UserResponse> {
        val users = userRepository.findAll()
        return users.map { userMapper.toResponse(it) }
    }

    fun createUser(username: String, email: String, password: String, verifyEmail: Boolean, role: Role, isActive: Boolean): UserResponse {
        
        if (userRepository.existsByUsername(username)) {
            throw IllegalArgumentException("Username already exists")
        }
        if (userRepository.existsByEmail(email)) {
            throw IllegalArgumentException("Email already exists")
        }
        
        val savedUser = userRepository.save(User(
            username = username,
            email = email,
            password = password,
            verifyEmail = verifyEmail,
            role = role,
            isActive = isActive
        ))
        return userMapper.toResponse(savedUser)

    }

    fun updateUser(id: Long, email: String, verifyEmail: Boolean, role: Role, isActive: Boolean): UserResponse {
       
        val user = userRepository.findById(id).orElseThrow { IllegalArgumentException("User not found") }

        if (user.email != email && userRepository.existsByEmail(email)) {
            throw IllegalArgumentException("Email already exists")
        }

        val updatedUser = user.copy(
            email = email,
            verifyEmail = verifyEmail,
            role = role,
            isActive = isActive
        )
        val savedUser = userRepository.save(updatedUser)
        return userMapper.toResponse(savedUser)

    }

    fun deleteUser(id: Long) {
        val user = userRepository.findById(id).orElseThrow { IllegalArgumentException("User not found") }
        userRepository.save(user.copy(isActive = false))    

    }

}
