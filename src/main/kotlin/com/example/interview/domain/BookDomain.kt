package com.example.interview.domain

import java.util.UUID

data class BookDomain(
    val id: UUID? = null,
    val name: String,
    val authorId: UUID,
    val year: Int? = null,
    val author: AuthorDomain? = null
) {
    init {
        require(name.isNotBlank()) { "Book name must not be blank" }
    }
}
