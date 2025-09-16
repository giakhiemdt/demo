package com.example.demo.controller

import com.example.demo.entity.user.UserDetail
import com.example.demo.service.UserDetailService
import com.example.demo.dto.ResponseModel
import com.example.demo.dto.request.UpdateUserDetailRequest
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/user-details")
class UserDetailController(
    private val userDetailService: UserDetailService
) {

    @GetMapping("")
    fun getUserDetail(): ResponseModel {
        val detail = userDetailService.getProfile()
        return ResponseModel.success(detail, "User detail retrieved successfully")
    }

    @PutMapping("")
    fun updateUserDetail(
        @RequestBody req: UpdateUserDetailRequest
    ): ResponseModel {
        val updated = userDetailService.updateProfile(req.firstName, req.lastName, req.birthDay)
        return ResponseModel.success(updated, "User detail updated successfully")
    }

}
