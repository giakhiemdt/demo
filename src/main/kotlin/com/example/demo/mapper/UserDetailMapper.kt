package com.example.demo.mapper

import com.example.demo.dto.response.UserDetailResponse
import com.example.demo.entity.user.UserDetail
import org.mapstruct.Context
import org.mapstruct.InheritInverseConfiguration
import org.mapstruct.Mapper
import org.mapstruct.Mapping


@Mapper(componentModel = "spring")
interface UserDetailMapper {
    fun toResponse(userDetail: UserDetail): UserDetailResponse
}
