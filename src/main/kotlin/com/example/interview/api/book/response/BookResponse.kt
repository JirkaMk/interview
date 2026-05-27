package com.example.interview.api.book.response

import java.util.UUID

data class BookResponse(
    val id: UUID,
    val name: String,
    val authorId: UUID,
    val year: Int?
)