package com.example.interview.service

import com.example.interview.domain.BookDomain
import java.util.UUID


interface BookService {

    fun createBook(book: BookDomain): BookDomain

    fun getBookDetail(bookId: UUID): BookDomain?
}