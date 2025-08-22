package org.example.controller

import org.example.demo.dto.CreateNoteRequest
import org.example.demo.model.Note
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/notes")
class NoteController {

    private val notes = mutableListOf<Note>()
    private var counter = 1

    @GetMapping
    fun getAll(): List<Note> = notes

    @PostMapping
    fun add(@RequestBody request: CreateNoteRequest): Note {
        val note = Note(counter++, request.text)
        notes.add(note)
        return note
    }
}
