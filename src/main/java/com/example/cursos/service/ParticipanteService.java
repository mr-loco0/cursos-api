package com.example.cursos.service;

import com.example.cursos.dto.ParticipanteRequest;
import com.example.cursos.dto.ParticipanteResponse;
import com.example.cursos.exception.RecursoNoEncontradoException;
import com.example.cursos.exception.ReglaNegocioException;
import com.example.cursos.model.Participante;
import com.example.cursos.repository.InscripcionRepository;
import com.example.cursos.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Lógica de negocio de los participantes.
 * Regla principal: el correo no puede repetirse (evita participantes duplicados).
 */
@Service
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;
    private final InscripcionRepository inscripcionRepository;

    public ParticipanteService(ParticipanteRepository participanteRepository,
                               InscripcionRepository inscripcionRepository) {
        this.participanteRepository = participanteRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    @Transactional(readOnly = true)
    public List<ParticipanteResponse> listar() {
        return participanteRepository.findAll().stream().map(ParticipanteResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ParticipanteResponse obtener(Long id) {
        return ParticipanteResponse.de(buscarEntidad(id));
    }

    @Transactional
    public ParticipanteResponse crear(ParticipanteRequest solicitud) {
        String correo = solicitud.correo().trim();
        if (participanteRepository.existsByCorreoIgnoreCase(correo)) {
            throw new ReglaNegocioException("Ya existe un participante con el correo " + correo);
        }
        Participante participante = new Participante(solicitud.nombre().trim(), correo);
        return ParticipanteResponse.de(participanteRepository.save(participante));
    }

    @Transactional
    public ParticipanteResponse actualizar(Long id, ParticipanteRequest solicitud) {
        Participante participante = buscarEntidad(id);
        String correo = solicitud.correo().trim();
        if (participanteRepository.existsByCorreoIgnoreCaseAndIdNot(correo, id)) {
            throw new ReglaNegocioException("Ya existe otro participante con el correo " + correo);
        }
        participante.setNombre(solicitud.nombre().trim());
        participante.setCorreo(correo);
        return ParticipanteResponse.de(participante);
    }

    /** Elimina un participante. Regla: solo si no tiene inscripciones. */
    @Transactional
    public void eliminar(Long id) {
        Participante participante = buscarEntidad(id);
        if (inscripcionRepository.countByParticipanteId(id) > 0) {
            throw new ReglaNegocioException("No se puede eliminar al participante porque tiene inscripciones");
        }
        participanteRepository.delete(participante);
    }

    private Participante buscarEntidad(Long id) {
        return participanteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el participante con id " + id));
    }
}
