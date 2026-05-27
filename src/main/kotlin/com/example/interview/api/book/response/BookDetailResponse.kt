package com.example.interview.api.book.response

import com.example.interview.api.author.response.AuthorResponse
import java.util.UUID

data class BookDetailResponse(
    val id: UUID,
    val name: String,
    val year: Int?,
    val author: AuthorResponse
)