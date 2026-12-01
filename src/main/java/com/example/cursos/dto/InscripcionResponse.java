package com.example.cursos.dto;

import com.example.cursos.model.Inscripcion;

import java.time.LocalDateTime;

/** Datos de una inscripción que el servicio devuelve al cliente (ya con los nombres del curso y la persona). */
public record InscripcionResponse(
        Long id,
        Long cursoId,
        String cursoNombre,
        Long participanteId,
        String participanteNombre,
        String participanteCorreo,
        LocalDateTime fechaInscripcion) {

    public static InscripcionResponse de(Inscripcion inscripcion) {
        return new InscripcionResponse(
                inscripcion.getId(),
                inscripcion.getCurso().getId(),
                inscripcion.getCurso().getNombre(),
                inscripcion.getParticipante().getId(),
                inscripcion.getParticipante().getNombre(),
                inscripcion.getParticipante().getCorreo(),
                inscripcion.getFechaInscripcion());
    }
}
