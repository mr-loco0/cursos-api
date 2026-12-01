package com.example.cursos.dto;

import com.example.cursos.model.Curso;

/**
 * Datos de un curso que el servicio devuelve al cliente.
 * Además de los datos del curso incluye cuántos están inscritos y cuántos lugares quedan.
 */
public record CursoResponse(
        Long id,
        String nombre,
        String descripcion,
        String instructor,
        int cupo,
        long inscritos,
        long cuposDisponibles) {

    /** Convierte la entidad Curso en la respuesta, calculando los lugares que quedan. */
    public static CursoResponse de(Curso curso, long inscritos) {
        long disponibles = Math.max(0, curso.getCupo() - inscritos);
        return new CursoResponse(curso.getId(), curso.getNombre(), curso.getDescripcion(),
                curso.getInstructor(), curso.getCupo(), inscritos, disponibles);
    }
}
