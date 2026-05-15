package com.server.notesapp.dto

import java.time.Instant
import java.util.Objects

class Dto {
    data class NoteRequestDto(
        val id: String?,
        val title: String,
        val content: String,
        val color: String,
        val ownerId: String?,
    )

    data class NoteResponseDto(
        val id: String?,
        val title: String,
        val content: String,
        val color: String,
        val createdAt: Instant
    )

    data class ApiResponse<T>(
        val success: Boolean,
        val statusCode: String,
        val message: String,
        val data: T?
    )
}