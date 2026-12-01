package com.example.cursos.dto;

import com.example.cursos.model.Participante;

/** Datos de un participante que el servicio devuelve al cliente. */
public record ParticipanteResponse(Long id, String nombre, String correo) {

    public static ParticipanteResponse de(Participante participante) {
        return new ParticipanteResponse(participante.getId(), participante.getNombre(), participante.getCorreo());
    }
}
