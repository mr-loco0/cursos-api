package com.example.cursos.exception;

/**
 * Se lanza cuando una operación rompe una regla del negocio: inscripción duplicada,
 * curso sin cupo, correo repetido, etc. (responde 409).
 */
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
