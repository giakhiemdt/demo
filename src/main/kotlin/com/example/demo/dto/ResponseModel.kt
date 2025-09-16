package com.example.demo.dto

data class ResponseModel(
    val statusCode: Int,
    val message: String,
    val data: Any? = null
) {
    companion object {
        fun success(data: Any? = null, message: String = "Success"): ResponseModel {
            return ResponseModel(200, message, data)
        }

        fun error(statusCode: Int = 400, message: String = "Failed"): ResponseModel {
            return ResponseModel(statusCode, message, null)
        }
    }
}

