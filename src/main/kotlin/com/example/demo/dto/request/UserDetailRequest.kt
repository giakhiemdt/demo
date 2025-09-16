package com.example.demo.dto.request

import java.time.LocalDate

data class UpdateUserDetailRequest(
    val firstName: String? = null,
    val lastName: String? = null,
    val birthDay: LocalDate? = null,
)
