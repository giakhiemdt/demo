package com.example.demo.repository.user

import com.example.demo.entity.user.EmailToken
import com.example.demo.entity.user.User
import com.example.demo.enum.Mail
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface EmailRepository : JpaRepository<EmailToken, Long> {
    fun findByToken(token: String): EmailToken?
    fun findByTokenAndType(token: String, type: Mail): EmailToken?
    fun findByUserAndType(user: User, type: Mail): EmailToken?
}
