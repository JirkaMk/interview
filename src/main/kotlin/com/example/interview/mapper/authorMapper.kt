package com.example.interview.mapper

import com.example.interview.api.author.request.CreateAuthorRequest
import com.example.interview.api.author.response.AuthorResponse
import com.example.interview.domain.AuthorDomain

fun CreateAuthorRequest.toDomain(): AuthorDomain =
    AuthorDomain(
        name = name,
        surname = surname,
        birthDate = birthDate,
    )

fun AuthorDomain.toResponse(): AuthorResponse =
    AuthorResponse(
        id = requireNotNull(id) { "Saved author id must not be null" },
        name = name,
        surname = surname,
        birthDate = birthDate,
    )