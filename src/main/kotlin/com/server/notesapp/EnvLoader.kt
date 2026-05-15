package com.server.notesapp

import io.github.cdimascio.dotenv.Dotenv
import org.springframework.context.annotation.Configuration

@Configuration
class EnvLoader {
    companion object {
        init {
            Dotenv.configure()
                .ignoreIfMissing()
                .load()
                .entries()
                .forEach { entry ->
                    if(System.getenv(entry.key) == null) {
                        System.setProperty(entry.key, entry.value)
                    }
                }
        }
    }
}
