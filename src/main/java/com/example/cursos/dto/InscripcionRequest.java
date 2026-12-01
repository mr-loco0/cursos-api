package com.example.cursos.dto;

import jakarta.validation.constraints.NotNull;

/** Datos para inscribir a un participante en un curso: solo hacen falta los dos identificadores. */
public record InscripcionRequest(
        @NotNull(message = "Debes indicar el curso")
        Long cursoId,

        @NotNull(message = "Debes indicar el participante")
        Long participanteId) {
}
