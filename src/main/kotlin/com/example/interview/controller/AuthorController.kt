package com.example.interview.controller

import com.example.interview.api.author.request.CreateAuthorRequest
import com.example.interview.api.author.response.AuthorResponse
import com.example.interview.mapper.toDomain
import com.example.interview.mapper.toResponse
import com.example.interview.service.AuthorService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.net.URI

@RestController
@RequestMapping("/authors")
class AuthorController(
    private val authorService: AuthorService,
) {

    @PostMapping
    fun createAuthor(@RequestBody request: CreateAuthorRequest): ResponseEntity<AuthorResponse> {
        val savedAuthor = authorService.createAuthor(
            request.toDomain(),
        )

        return ResponseEntity
            .created(URI.create("/authors/${savedAuthor.id}"))
            .body(savedAuthor.toResponse())
    }

    @GetMapping
    fun getAllAuthors(): List<AuthorResponse> {
        return authorService
            .getAllAuthors()
            .map { it.toResponse() }
    }
}