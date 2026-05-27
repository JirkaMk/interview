package com.example.interview.api.author.request

import java.time.LocalDate

data class CreateAuthorRequest(
    val name: String,
    val surname: String,
    val birthDate: LocalDate? = null,
) {
    init {
        require(name.isNotBlank()) { "Author name must not be blank" }
        require(surname.isNotBlank()) { "Author surname must not be blank" }
    }
}
