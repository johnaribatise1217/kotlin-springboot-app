package com.server.notesapp.models

import org.bson.types.ObjectId
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant

@Document(collation = "notes")
data class Note (
    val title: String,
    val content: String,
    val color: String,
    val ownerId: ObjectId,

    @CreatedDate
    val createdAt: Instant = Instant.now(),

    @Id val id: ObjectId = ObjectId.get()
)