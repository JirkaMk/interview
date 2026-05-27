package com.example.interview.controller

import com.example.interview.api.book.request.CreateBookRequest
import com.example.interview.api.book.response.BookDetailResponse
import com.example.interview.api.book.response.BookResponse
import com.example.interview.mapper.toDetailResponse
import com.example.interview.mapper.toDomain
import com.example.interview.mapper.toResponse
import com.example.interview.service.BookService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/books")
class BookController(
    private val bookService: BookService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createBook(@RequestBody request: CreateBookRequest): BookResponse {
        require(request.name.isNotBlank()) { "Book name must not be blank" }

        val createdBook = bookService.createBook(request.toDomain())

        return createdBook.toResponse()
    }

    @GetMapping("/{bookId}")
    fun getBookDetail(@PathVariable bookId: UUID): BookDetailResponse {
        return bookService.getBookDetail(bookId)?.toDetailResponse()
            ?: throw NoSuchElementException("Book with id $bookId does not exist")
    }
}