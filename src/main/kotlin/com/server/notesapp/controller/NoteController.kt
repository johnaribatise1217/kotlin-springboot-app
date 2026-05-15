package com.server.notesapp.controller

import com.server.notesapp.dto.Dto
import com.server.notesapp.service.notes.NoteService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/notes")
class NoteController (
    private val noteService: NoteService
) {

    @PostMapping()
    fun createNote(@RequestBody note: Dto.NoteRequestDto): ResponseEntity<Dto.ApiResponse<Any>> {
        noteService.saveNote(note)
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(Dto.ApiResponse(
            success = true,
            statusCode = "201",
            message = "Note successful",
            data = null
        ))
    }

    @GetMapping
    fun getNotesByOwner(
        @RequestParam ownerId: String
    ): ResponseEntity<Dto.ApiResponse<List<Dto.NoteResponseDto>>> =
        noteService.findByOwnerId(ownerId)
            .takeIf { it.isNotEmpty() }
            .let { notes ->
                ResponseEntity.ok(
                    Dto.ApiResponse(
                        success = notes != null,
                        statusCode = "200",
                        message = if (notes != null) "Notes fetched successfully" else "No notes found",
                        data = notes
                    )
                )
            }
}