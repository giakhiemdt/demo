package com.example.demo.controller
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import com.example.demo.dto.ResponseModel
import com.example.demo.service.UserService

import com.example.demo.dto.request.CreateUserRequest
import com.example.demo.dto.request.UpdateUserRequest

@RestController
@RequestMapping("/api/user/")
class UserController (
    val userService: UserService
) {

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): ResponseModel {
        return ResponseModel.success(userService.getUser(id), "User retrieved successfully")
    }

    @GetMapping("")
    fun getAllUsers(): ResponseModel {
        return ResponseModel.success(userService.getAllUsers(), "All users retrieved successfully")
    }

    @PostMapping("")
    fun createUser(@RequestBody req: CreateUserRequest): ResponseModel {
        userService.createUser(req.username, req.email, req.password, req.verifyEmail, req.role, req.isActive)
        return ResponseModel.success(null, "User created successfully")
    }

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Long, @RequestBody req: UpdateUserRequest): ResponseModel {
        userService.updateUser(id, req.email, req.verifyEmail, req.role, req.isActive)
        return ResponseModel.success(null, "User updated successfully")
    }

    @PatchMapping("/{id}")
    fun deleteUser(@PathVariable id: Long): ResponseModel {
        userService.deleteUser(id)
        return ResponseModel.success(null, "User deleted successfully")
    }


}