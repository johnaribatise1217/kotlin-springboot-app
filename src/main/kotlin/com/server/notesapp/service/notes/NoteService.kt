package com.server.notesapp.service.notes

import com.server.notesapp.dto.Dto
import com.server.notesapp.models.Note
import com.server.notesapp.repository.NoteRepository
import org.bson.types.ObjectId
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class NoteService (
    private val noteRepository: NoteRepository
) {
    fun saveNote(createNote: Dto.NoteRequestDto) {
        try {
            val newNote = Note(
                id = createNote.id?.let { ObjectId(it) } ?: ObjectId.get(),
                title = createNote.title,
                content = createNote.content,
                color = createNote.color,
                createdAt = Instant.now(),
                ownerId = createNote.ownerId?.let { ObjectId(it) } ?: ObjectId.get(),
            )
            noteRepository.save(newNote)
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }

    fun findByOwnerId(ownerId: String): List<Dto.NoteResponseDto> {
        return noteRepository.findByOwnerId(ownerId).map {
            it.toResponse()
        }
    }
}

fun Note.toResponse(): Dto.NoteResponseDto {
    return Dto.NoteResponseDto(
        id = id.toHexString(),
        title = title,
        content = content,
        color = color,
        createdAt = createdAt,
    )
}