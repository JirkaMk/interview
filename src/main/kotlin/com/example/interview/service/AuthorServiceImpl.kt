package com.example.interview.service

import com.example.interview.domain.AuthorDomain
import com.example.interview.entity.Authors
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.springframework.stereotype.Service

@Service
class AuthorServiceImpl : AuthorService {

    override fun createAuthor(author: AuthorDomain): AuthorDomain =
        transaction {
            val id = Authors.insert {
                it[name] = author.name
                it[surname] = author.surname
                it[birthDate] = author.birthDate
            }[Authors.id].value

            author.copy(id = id)
        }

    override fun getAllAuthors(): List<AuthorDomain> =
        transaction {
            Authors
                .selectAll()
                .map { row ->
                    AuthorDomain(
                        id = row[Authors.id].value,
                        name = row[Authors.name],
                        surname = row[Authors.surname],
                        birthDate = row[Authors.birthDate]
                    )
                }
        }
}
