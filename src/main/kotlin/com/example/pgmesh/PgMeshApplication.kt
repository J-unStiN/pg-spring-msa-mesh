package com.example.pgmesh

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@EnableJpaAuditing
@SpringBootApplication
class PgMeshApplication

fun main(args: Array<String>) {
    runApplication<PgMeshApplication>(*args)
}
