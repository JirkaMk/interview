package com.example.interview.entity

import org.jetbrains.exposed.v1.core.dao.id.java.UUIDTable

object Books : UUIDTable("book", "id") {
    val name = varchar("name", 255)
    val year = integer("book_year").nullable()

    val authorId = reference(
        name = "author_id",
        foreign = Authors
    )
}
