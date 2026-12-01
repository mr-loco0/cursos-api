package com.example.cursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del servicio web de inscripción a cursos.
 * Al ejecutarse, Spring Boot levanta el servidor (Tomcat) en el puerto 8080,
 * detecta las entidades, repositorios, servicios y controladores, y los conecta entre sí.
 */
@SpringBootApplication
public class CursosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CursosApiApplication.class, args);
    }
}
