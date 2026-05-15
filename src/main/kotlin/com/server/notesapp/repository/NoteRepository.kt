package com.server.notesapp.repository

import com.server.notesapp.models.Note
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface NoteRepository: MongoRepository<Note, ObjectId> {
    fun findByOwnerId(owner: String): List<Note>
}

fun temp(repository: NoteRepository) {

}