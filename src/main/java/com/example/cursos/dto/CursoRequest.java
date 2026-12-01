package com.example.cursos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Datos que el cliente envía para crear o editar un curso.
 * Las anotaciones validan la información ANTES de que llegue a la lógica del negocio.
 */
public record CursoRequest(
        @NotBlank(message = "El nombre del curso es obligatorio")
        @Size(max = 120, message = "El nombre no puede pasar de 120 caracteres")
        String nombre,

        @Size(max = 500, message = "La descripción no puede pasar de 500 caracteres")
        String descripcion,

        @Size(max = 120, message = "El instructor no puede pasar de 120 caracteres")
        String instructor,

        @Min(value = 1, message = "El cupo debe ser de al menos 1 persona")
        int cupo) {
}
