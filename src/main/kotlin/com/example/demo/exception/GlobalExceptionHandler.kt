// package com.example.demo.exception

// import com.example.demo.dto.ResponseModel
// import org.springframework.http.HttpStatus
// import org.springframework.web.bind.annotation.ExceptionHandler
// import org.springframework.web.bind.annotation.RestControllerAdvice

// @RestControllerAdvice
// class GlobalExceptionHandler {

//     @ExceptionHandler(IllegalArgumentException::class)
//     fun handleIllegalArgumentException(e: IllegalArgumentException): ResponseModel {
//         return ResponseModel.error(
//             statusCode = HttpStatus.BAD_REQUEST.value(),
//             message = e.message ?: "Invalid request"
//         )
//     }

//     @ExceptionHandler(Exception::class)
//     fun handleGeneralException(e: Exception): ResponseModel {
//         return ResponseModel.error(
//             statusCode = HttpStatus.INTERNAL_SERVER_ERROR.value(),
//             message = "Unexpected error: ${e.message}"
//         )
//     }
// }
