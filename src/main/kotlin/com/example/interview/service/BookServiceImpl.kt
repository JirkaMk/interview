package com.example.interview.service

import com.example.interview.domain.AuthorDomain
import com.example.interview.domain.BookDomain
import com.example.interview.entity.Authors
import com.example.interview.entity.Books
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.insertAndGetId
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class BookServiceImpl : BookService {

    override fun createBook(book: BookDomain): BookDomain {
        require(book.name.isNotBlank()) { "Book name must not be blank" }

        return transaction {
            val authorExists = Authors
                .selectAll()
                .where { Authors.id eq EntityID(book.authorId, Authors) }
                .singleOrNull() != null

            if (!authorExists) {
                throw IllegalArgumentException("Author with id ${book.authorId} does not exist")
            }

            val generatedBookId = Books.insertAndGetId {
                it[name] = book.name
                it[authorId] = EntityID(book.authorId, Authors)
                it[year] = book.year
            }

            book.copy(id = generatedBookId.value)
        }
    }

    override fun getBookDetail(bookId: UUID): BookDomain? = transaction {
        Books
            .innerJoin(Authors)
            .selectAll()
            .where { Books.id eq EntityID(bookId, Books) }
            .singleOrNull()
            ?.let { row ->
                BookDomain(
                    id = row[Books.id].value,
                    name = row[Books.name],
                    year = row[Books.year],
                    authorId = row[Books.authorId].value,
                    author = AuthorDomain(
                        id = row[Authors.id].value,
                        name = row[Authors.name],
                        surname = row[Authors.surname],
                        birthDate = row[Authors.birthDate]
                    )
                )
            }
    }
}