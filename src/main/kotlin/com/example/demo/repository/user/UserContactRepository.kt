package com.example.demo.repository.user

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import com.example.demo.entity.user.UserContact

@Repository
interface UserContactRepository : JpaRepository<UserContact, Long> {
    fun findByUserId(userId: Long): List<UserContact>
    fun findByIsDefault(isDefault: Boolean): UserContact?
}