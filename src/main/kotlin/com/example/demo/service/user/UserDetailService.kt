package com.example.demo.service.user

import org.springframework.stereotype.Service
import org.springframework.security.core.context.SecurityContextHolder
import com.example.demo.repository.user.UserRepository
import com.example.demo.repository.user.UserDetailRepository
import com.example.demo.entity.user.UserDetail
import com.example.demo.mapper.UserDetailMapper
import com.example.demo.dto.response.UserDetailResponse
import java.time.LocalDate

@Service
class UserDetailService(
    private val userRepository: UserRepository,
    private val userDetailRepository: UserDetailRepository,
    private val userDetailMapper: UserDetailMapper
) {
    fun getProfile(): UserDetailResponse {
        val authentication = SecurityContextHolder.getContext().authentication
        val username = authentication.name   
        val user = userRepository.findByUsername(username)
            ?: throw IllegalArgumentException("User not found!")

        val detail = user.userDetail

        return userDetailMapper.toResponse(detail!!)
    }

    fun updateProfile(
        firstName: String?,
        lastName: String?,
        birthDay: LocalDate?,
    ): UserDetailResponse {
        val authentication = SecurityContextHolder.getContext().authentication
        val username = authentication.name   
        val user = userRepository.findByUsername(username)
            ?: throw IllegalArgumentException("User not found!")
    
        // Nếu user chưa có userDetail thì tạo mới
        val currentDetail = user.userDetail ?: UserDetail(user = user)
    
        val updated = currentDetail.copy(
            firstName = firstName ?: currentDetail.firstName,
            lastName = lastName ?: currentDetail.lastName,
            birthDay = birthDay ?: currentDetail.birthDay, 
        )
    
        return userDetailMapper.toResponse(userDetailRepository.save(updated))
    }
    
}
