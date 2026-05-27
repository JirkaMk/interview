package com.example.interview.domain

import java.time.LocalDate
import java.util.UUID

data class AuthorDomain(
    val id: UUID? = null,
    val name: String,
    val surname: String,
    val birthDate: LocalDate? = null,
) {
    init {
        require(name.isNotBlank()) { "Author name must not be blank" }
        require(surname.isNotBlank()) { "Author surname must not be blank" }
    }
}
