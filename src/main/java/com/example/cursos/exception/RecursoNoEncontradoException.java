package com.example.cursos.exception;

/** Se lanza cuando se pide un curso, participante o inscripción que no existe (responde 404). */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
