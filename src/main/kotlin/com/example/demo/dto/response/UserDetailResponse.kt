package com.example.demo.dto.response
import java.time.LocalDate

data class UserDetailResponse(
    val firstName: String?,
    val lastName: String?,
    val birthDay: LocalDate?,
)
