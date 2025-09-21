package br.com.fiap.mindtek.model

import java.time.LocalDateTime

data class Register(
    val id: Long,
    val creationDate: LocalDateTime,
    val name: String,
    val email: String,
    val password: String,
    val confirmPassword: String
)
