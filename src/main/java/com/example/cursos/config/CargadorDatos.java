package com.example.cursos.config;

import com.example.cursos.model.Curso;
import com.example.cursos.model.Participante;
import com.example.cursos.repository.CursoRepository;
import com.example.cursos.repository.ParticipanteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Carga datos de ejemplo la primera vez que se enciende el servidor (si las tablas están vacías),
 * para poder probar el sistema sin registrar todo a mano.
 * por si se te olvida w: http://localhost:8080/api/cursos y el: .\mvnw.cmd spring-boot:run
 */

@Component
public class CargadorDatos implements CommandLineRunner {

    private final CursoRepository cursoRepository;
    private final ParticipanteRepository participanteRepository;

    public CargadorDatos(CursoRepository cursoRepository, ParticipanteRepository participanteRepository) {
        this.cursoRepository = cursoRepository;
        this.participanteRepository = participanteRepository;
    }

    @Override
    public void run(String... args) {
        if (cursoRepository.count() == 0) {
            cursoRepository.saveAll(List.of(
                    new Curso("Introducción a Java", "Fundamentos de programación orientada a objetos", "Ing. Marta López", 20),
                    new Curso("Desarrollo web con Spring Boot", "Servicios REST y aplicaciones web con Thymeleaf", "Ing. Carlos Méndez", 15),
                    new Curso("Bases de datos con MySQL", "Diseño de tablas y consultas SQL", "Lic. Ana Ruiz", 3)));
        }
        if (participanteRepository.count() == 0) {
            participanteRepository.saveAll(List.of(
                    new Participante("Juan Pérez", "juan.perez@correo.com"),
                    new Participante("María García", "maria.garcia@correo.com"),
                    new Participante("Luis Hernández", "luis.hernandez@correo.com"),
                    new Participante("Sofía Ramírez", "sofia.ramirez@correo.com")));
        }
    }
}
