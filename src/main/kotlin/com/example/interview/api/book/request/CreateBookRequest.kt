package com.example.interview.api.book.request

import java.util.UUID

data class CreateBookRequest(
    val name: String,
    val authorId: UUID,
    val year: Int? = null
)