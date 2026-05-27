package com.example.interview.entity

import org.jetbrains.exposed.v1.core.dao.id.java.UUIDTable
import org.jetbrains.exposed.v1.javatime.date

object Authors : UUIDTable("author", "id") {
    val name = varchar("name", 255)
    val surname = varchar("surname", 255)
    val birthDate = date("birth_date").nullable()
}
