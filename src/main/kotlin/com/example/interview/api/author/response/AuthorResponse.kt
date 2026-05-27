package com.example.interview.api.author.response

import java.time.LocalDate
import java.util.UUID

data class AuthorResponse(
    val id: UUID,
    val name: String,
    val surname: String,
    val birthDate: LocalDate? = null,
)
