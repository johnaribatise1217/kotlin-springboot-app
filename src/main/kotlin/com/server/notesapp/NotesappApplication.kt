package com.server.notesapp

import io.github.cdimascio.dotenv.Dotenv
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NotesappApplication {
}

fun main(args: Array<String>) {
    val dotenv = Dotenv.configure()
        .ignoreIfMissing()
        .load()

    dotenv.entries().forEach { (key, value) ->

        if (System.getenv(key) == null) {
            System.setProperty(key, value)
        }
    }

    runApplication<NotesappApplication>(*args)
}
