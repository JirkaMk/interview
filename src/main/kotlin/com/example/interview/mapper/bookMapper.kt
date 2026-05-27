package com.example.interview.mapper

import com.example.interview.api.book.request.CreateBookRequest
import com.example.interview.api.book.response.BookDetailResponse
import com.example.interview.api.book.response.BookResponse
import com.example.interview.domain.BookDomain

fun CreateBookRequest.toDomain(): BookDomain =
    BookDomain(
        name = name,
        authorId = authorId,
        year = year
    )

fun BookDomain.toResponse(): BookResponse =
    BookResponse(
        id = requireNotNull(id) { "Book id must not be null when mapping to response" },
        name = name,
        authorId = authorId,
        year = year
    )

fun BookDomain.toDetailResponse(): BookDetailResponse =
    BookDetailResponse(
        id = requireNotNull(id) { "Book id must not be null when mapping to detail response" },
        name = name,
        year = year,
        author = requireNotNull(author) { "Author must not be null when mapping to detail response" }
            .toResponse()
    )
