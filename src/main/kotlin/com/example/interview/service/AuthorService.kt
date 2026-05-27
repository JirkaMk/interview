package com.example.interview.service

import com.example.interview.domain.AuthorDomain

interface AuthorService {

    fun createAuthor(author: AuthorDomain): AuthorDomain

    fun getAllAuthors(): List<AuthorDomain>
}
